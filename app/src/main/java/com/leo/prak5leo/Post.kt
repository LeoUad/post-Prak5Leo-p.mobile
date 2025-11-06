package com.leo.prak5leo

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "post")
data class Post(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    var caption: String,
    var imageUri: String,
    var username: String = "User123"
)
