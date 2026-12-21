package br.joaoldsxyz.jldslauncher.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert

@Dao
interface LauncherDao {

    @Upsert
    suspend fun upsertFolder(folder: FolderEntity)

    @Upsert
    suspend fun upsertHomeItem(item: HomeItemEntity)

    @Upsert
    suspend fun upsertFolderApp(folderApp: FolderAppEntity)

    @Query("SELECT * FROM folders WHERE id = :folderId LIMIT 1")
    suspend fun folder(folderId: String): FolderEntity?

    @Query("SELECT * FROM folder_apps WHERE folderId = :folderId ORDER BY position ASC, appId ASC")
    suspend fun folderApps(folderId: String): List<FolderAppEntity>

    @Query("SELECT * FROM home_items ORDER BY position ASC, id ASC")
    suspend fun homeItems(): List<HomeItemEntity>

    @Transaction
    suspend fun deleteFolderCompletely(folderId: String) {
        deleteFolderApps(folderId)
        deleteHomeItem(folderId)
        deleteFolder(folderId)
    }

    @Query("DELETE FROM folder_apps WHERE folderId = :folderId")
    suspend fun deleteFolderApps(folderId: String)

    @Query("DELETE FROM home_items WHERE id = :folderId")
    suspend fun deleteHomeItem(folderId: String)

    @Query("DELETE FROM folders WHERE id = :folderId")
    suspend fun deleteFolder(folderId: String)
}
