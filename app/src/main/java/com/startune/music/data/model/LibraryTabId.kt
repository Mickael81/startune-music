package com.startune.music.data.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.startune.music.R

@Immutable
enum class LibraryTabId(
    val storageKey: String,
    @StringRes val titleRes: Int,
    val defaultSort: SortOption
) {
    SONGS("SONGS", R.string.artist_songs_title, SortOption.SongTitleAZ),
    ALBUMS("ALBUMS", R.string.library_tab_albums, SortOption.AlbumTitleAZ),
    ARTISTS("ARTIST", R.string.mix_artists_label, SortOption.ArtistNameAZ),
    ALBUM_ARTISTS("ALBUM_ARTIST", R.string.library_tab_album_artists, SortOption.ArtistNameAZ),
    PLAYLISTS("PLAYLISTS", R.string.backup_section_playlists_label, SortOption.PlaylistNameAZ),
    MIXES("MIXES", R.string.library_tab_mixes, SortOption.PlaylistNameAZ),
    FOLDERS("FOLDERS", R.string.manage_folders_title, SortOption.FolderNameAZ),
    LIKED("LIKED", R.string.library_tab_liked, SortOption.LikedSongDateLiked),
    GENRES("GENRES", R.string.mix_genres_label, SortOption.GenreNameAZ);

    companion object {
        fun fromStorageKey(key: String): LibraryTabId =
            entries.firstOrNull { it.storageKey == key } ?: SONGS
    }
}

fun String.toLibraryTabIdOrNull(): LibraryTabId? =
    LibraryTabId.entries.firstOrNull { it.storageKey == this }