package br.joaoldsxyz.jldslauncher.data

import androidx.room.Entity

@Entity(
    tableName = "folder_apps",
    primaryKeys = ["folderId", "appId"]
)
data class FolderAppEntity(
    val folderId: String,
    val appId: String,
    val position: Int
)
