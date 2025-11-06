package com.leo.prak5leo

import androidx.lifecycle.LiveData
import androidx.room.*
import androidx.room.Insert

@Dao
interface PostDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(post: Post)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(posts: List<Post>)

    @Query("SELECT * FROM post ORDER BY id DESC")
    suspend fun getAllPosts(): List<Post>

    @Query("SELECT * FROM post ORDER BY id DESC")
    fun getAllPostsLive(): LiveData<List<Post>>

    @Update
    suspend fun update(post: Post)

    @Delete
    suspend fun delete(post: Post)
}
