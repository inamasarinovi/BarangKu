package com.example.barangku.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.barangku.data.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostViewModel(
    private val repository: PostRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<PostUiState>(PostUiState.Loading)

    val uiState: StateFlow<PostUiState> =
        _uiState.asStateFlow()

    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = PostUiState.Loading

            _uiState.value = try {
                val data = repository.refreshPosts()

                if (data.isEmpty()) {
                    PostUiState.Empty
                } else {
                    PostUiState.Success(data)
                }

            } catch (e: Exception) {
                PostUiState.Error(
                    e.message ?: "Gagal memuat data"
                )
            }
        }
    }
}
