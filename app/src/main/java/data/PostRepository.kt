
package com.example.barangku.data

class PostRepository(
    private val api: PostApiService
) {

    suspend fun refreshPosts(): List<PostDto> {
        return api.getPosts()
    }

    suspend fun getPost(id: Int): PostDto {
        return api.getPost(id)
    }
}
