
package com.example.barangku.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.barangku.data.PostRepository
import com.example.barangku.repository.BarangRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class PostViewModel(
    private val repository: PostRepository,
    private val barangRepository: BarangRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<PostUiState>(PostUiState.Loading)

    val uiState: StateFlow<PostUiState> =
        _uiState.asStateFlow()

    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = PostUiState.Loading

            try {
                combine(
                    repository.observePosts(),
                    barangRepository.getAllBarang()
                ) { posts, barang ->
                    if (posts.isEmpty()) {
                        PostUiState.Empty
                    } else {
                        PostUiState.Success(
                            posts = posts,
                            totalBarang = barang.size
                        )
                    }
                }
                    .onStart {
                        _uiState.value = PostUiState.Loading
                    }
                    .catch { e ->
                        if (e is CancellationException) throw e

                        _uiState.value = PostUiState.Error(
                            e.message ?: "Gagal memuat data"
                        )
                    }
                    .collect { state ->
                        _uiState.value = state
                    }

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(
                    e.message ?: "Gagal memuat data"
                )
            }
        }
    }
}
