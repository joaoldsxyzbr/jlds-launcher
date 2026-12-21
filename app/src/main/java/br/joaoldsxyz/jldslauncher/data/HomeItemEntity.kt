package br.joaoldsxyz.jldslauncher.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "home_items")
data class HomeItemEntity(
    @PrimaryKey val id: String,
    val type: String,
    val position: Int,
    val isDock: Boolean
)
