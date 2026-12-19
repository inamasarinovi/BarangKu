
package com.example.barangku.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.barangku.data.PostRepository
import com.example.barangku.repository.BarangRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class PostViewModel(
    private val repository: PostRepository,
    private val barangRepository: BarangRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<PostUiState>(PostUiState.Loading)

    val uiState: StateFlow<PostUiState> =
        _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    val searchQuery: StateFlow<String> =
        _searchQuery.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun loadPosts() {
        viewModelScope.launch {
            combine(
                repository.observePosts(),
                barangRepository.getAllBarang(),
                searchQuery
                    .debounce(400)
                    .distinctUntilChanged()
            ) { posts, barang, query ->

                val filteredPosts = posts.filter {
                    it.title.contains(query, ignoreCase = true)
                }

                if (filteredPosts.isEmpty()) {
                    PostUiState.Empty
                } else {
                    PostUiState.Success(
                        posts = filteredPosts,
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
        }
    }
}
