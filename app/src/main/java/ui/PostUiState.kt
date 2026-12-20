
package com.example.barangku.ui

import com.example.barangku.data.PostDto

sealed interface PostUiState {
    data object Loading : PostUiState

    data class Refreshing(
        val posts: List<PostDto>,
        val totalBarang: Int
    ) : PostUiState

    data class Success(
        val posts: List<PostDto>,
        val totalBarang: Int
    ) : PostUiState

    data object Empty : PostUiState

    data class Error(
        val message: String
    ) : PostUiState
}
