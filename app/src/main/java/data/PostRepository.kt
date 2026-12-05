package com.example.barangku.data

class PostRepository(
    private val api: PostApiService
) {

    suspend fun getPosts(): List<PostDto> =
        api.getPosts()

    suspend fun getPost(id: Int): PostDto =
        api.getPost(id)
}
