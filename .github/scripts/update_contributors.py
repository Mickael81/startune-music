#!/usr/bin/env python3
"""Fetch GitHub contributors and Crowdin translators into app/src/main/assets/contributors.json."""

from __future__ import annotations

import json
import os
import sys
import time
import urllib.error
import urllib.request
from pathlib import Path
from typing import Any

MAINTAINER_IDS = {
    "abdrhmniqbal",
    "lostf1sh",
    "theovilardo",
}

IGNORED_BOT_IDS = {
    "crowdin-bot",
    "dependabot[bot]",
    "github-actions[bot]",
    "renovate[bot]",
}

OUTPUT_PATH = Path("app/src/main/assets/contributors.json")


def http_json(url: str, headers: dict[str, str], method: str = "GET", body: dict[str, Any] | None = None) -> Any:
    data = json.dumps(body).encode("utf-8") if body is not None else None
    req = urllib.request.Request(url, data=data, headers=headers, method=method)
    with urllib.request.urlopen(req, timeout=30) as resp:
        return json.loads(resp.read().decode("utf-8"))


def fetch_github_contributors(repo: str, token: str | None) -> list[dict[str, Any]]:
    headers = {
        "Accept": "application/vnd.github+json",
        "User-Agent": "StartuneMusic-Contributors-Action",
    }
    if token:
        headers["Authorization"] = f"Bearer {token}"

    results: list[dict[str, Any]] = []
    page = 1
    while True:
        url = f"https://api.github.com/repos/{repo}/contributors?per_page=100&page={page}"
        batch = http_json(url, headers)
        if not isinstance(batch, list) or not batch:
            break
        for item in batch:
            login = (item.get("login") or "").strip()
            if not login:
                continue
            if item.get("type") == "Bot" or login.endswith("[bot]") or login.lower() in IGNORED_BOT_IDS:
                continue
            results.append(
                {
                    "id": login.lower(),
                    "displayName": f"@{login}",
                    "avatarUrl": item.get("avatar_url"),
                    "profileUrl": item.get("html_url") or f"https://github.com/{login}",
                    "contributions": int(item.get("contributions") or 0),
                }
            )
        if len(batch) < 100:
            break
        page += 1
    return results


def fetch_crowdin_translators(project_id: str, token: str) -> list[dict[str, Any]]:
    headers = {
        "Authorization": f"Bearer {token}",
        "Content-Type": "application/json",
        "User-Agent": "StartuneMusic-Contributors-Action",
    }
    base = f"https://api.crowdin.com/api/v2/projects/{project_id}"

    # 1. Generate Top Members report to only include people who actually translated/approved words.
    try:
        report_req = http_json(
            f"{base}/reports",
            headers,
            method="POST",
            body={
                "name": "top-members",
                "schema": {
                    "unit": "words",
                    "format": "json",
                },
            },
        )
        report_id = report_req["data"]["identifier"]
        for _ in range(20):
            status = http_json(f"{base}/reports/{report_id}", headers)
            if status["data"]["status"] == "finished":
                dl = http_json(f"{base}/reports/{report_id}/download", headers)
                dl_url = dl["data"]["url"]
                with urllib.request.urlopen(dl_url, timeout=30) as resp:
                    report_data = json.loads(resp.read().decode("utf-8"))
                translators: list[dict[str, Any]] = []
                for row in report_data.get("data", []):
                    user = row.get("user") or {}
                    username = (user.get("username") or "").strip()
                    if not username or username.lower() in IGNORED_BOT_IDS:
                        continue
                    translated = int(row.get("translated") or 0)
                    approved = int(row.get("approved") or 0)
                    if translated + approved <= 0:
                        continue
                    full_name = (user.get("fullName") or "").strip()
                    display = full_name if full_name else f"@{username}"
                    translators.append(
                        {
                            "id": username.lower(),
                            "displayName": display,
                            "avatarUrl": user.get("avatarUrl"),
                            "profileUrl": f"https://crowdin.com/profile/{username}",
                        }
                    )
                if translators:
                    return translators
                break
            if status["data"]["status"] in {"failed", "canceled"}:
                break
            time.sleep(2)
    except Exception as exc:
        print(f"Crowdin top-members report failed, falling back to members list: {exc}", file=sys.stderr)

    # 2. Fallback: list project members (excluding owners/managers if possible).
    translators = []
    offset = 0
    limit = 500
    while True:
        resp = http_json(f"{base}/members?limit={limit}&offset={offset}", headers)
        rows = resp.get("data") or []
        if not rows:
            break
        for entry in rows:
            user = entry.get("data") or {}
            username = (user.get("username") or "").strip()
            role = (user.get("role") or "").lower()
            if not username or username.lower() in IGNORED_BOT_IDS:
                continue
            if role in {"owner", "manager"}:
                continue
            full_name = (user.get("fullName") or "").strip()
            translators.append(
                {
                    "id": username.lower(),
                    "displayName": full_name if full_name else f"@{username}",
                    "avatarUrl": user.get("avatarUrl"),
                    "profileUrl": f"https://crowdin.com/profile/{username}",
                }
            )
        if len(rows) < limit:
            break
        offset += limit
    return translators


def merge_contributors(
    github_list: list[dict[str, Any]],
    crowdin_list: list[dict[str, Any]],
) -> list[dict[str, Any]]:
    merged: dict[str, dict[str, Any]] = {}

    for gh in github_list:
        uid = gh["id"]
        if uid in MAINTAINER_IDS:
            continue
        merged[uid] = {
            "id": uid,
            "displayName": gh["displayName"],
            "avatarUrl": gh.get("avatarUrl"),
            "profileUrl": gh.get("profileUrl"),
            "sources": ["github"],
            "contributions": gh.get("contributions"),
        }

    for cr in crowdin_list:
        uid = cr["id"]
        if uid in MAINTAINER_IDS:
            continue
        if uid in merged:
            entry = merged[uid]
            if "crowdin" not in entry["sources"]:
                entry["sources"].append("crowdin")
            if not entry.get("avatarUrl") and cr.get("avatarUrl"):
                entry["avatarUrl"] = cr["avatarUrl"]
        else:
            merged[uid] = {
                "id": uid,
                "displayName": cr["displayName"],
                "avatarUrl": cr.get("avatarUrl"),
                "profileUrl": cr.get("profileUrl"),
                "sources": ["crowdin"],
                "contributions": None,
            }

    # Sort: both GitHub & Crowdin first, then GitHub (by contributions desc), then Crowdin (alphabetical).
    def sort_key(item: dict[str, Any]) -> tuple[int, int, str]:
        sources = item["sources"]
        rank = 0 if len(sources) > 1 else (1 if "github" in sources else 2)
        contribs = -(item.get("contributions") or 0)
        return (rank, contribs, item["displayName"].lower())

    ordered = sorted(merged.values(), key=sort_key)
    # Remove null contributions for cleaner JSON.
    for item in ordered:
        if item.get("contributions") is None:
            item.pop("contributions", None)
    return ordered


def main() -> int:
    repo = os.environ.get("GITHUB_REPOSITORY", "abdrhmniqbal/startune-music")
    github_token = os.environ.get("GITHUB_TOKEN")
    crowdin_project_id = os.environ.get("CROWDIN_PROJECT_ID", "").strip()
    crowdin_token = os.environ.get("CROWDIN_PERSONAL_TOKEN", "").strip()

    gh_contributors: list[dict[str, Any]] = []
    try:
        gh_contributors = fetch_github_contributors(repo, github_token)
        print(f"Fetched {len(gh_contributors)} GitHub contributors")
    except (urllib.error.URLError, TimeoutError, ValueError) as exc:
        print(f"Warning: failed to fetch GitHub contributors: {exc}", file=sys.stderr)

    cr_translators: list[dict[str, Any]] = []
    if crowdin_project_id and crowdin_token:
        try:
            cr_translators = fetch_crowdin_translators(crowdin_project_id, crowdin_token)
            print(f"Fetched {len(cr_translators)} Crowdin translators")
        except (urllib.error.URLError, TimeoutError, ValueError) as exc:
            print(f"Warning: failed to fetch Crowdin translators: {exc}", file=sys.stderr)
    else:
        print("CROWDIN_PROJECT_ID or CROWDIN_PERSONAL_TOKEN not set; skipping Crowdin fetch.")

    merged = merge_contributors(gh_contributors, cr_translators)
    OUTPUT_PATH.parent.mkdir(parents=True, exist_ok=True)
    OUTPUT_PATH.write_text(json.dumps(merged, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"Wrote {len(merged)} contributors to {OUTPUT_PATH}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
