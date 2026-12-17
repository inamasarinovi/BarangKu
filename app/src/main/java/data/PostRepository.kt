
package com.example.barangku.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class PostRepository(
    private val api: PostApiService
) {

    suspend fun refreshPosts(): List<PostDto> {
        return api.getPosts()
    }

    suspend fun getPost(id: Int): PostDto {
        return api.getPost(id)
    }

    fun observePosts(): Flow<List<PostDto>> = flow {
        emit(api.getPosts())
    }
}
