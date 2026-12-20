
package com.example.barangku.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.barangku.data.PostDto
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
import kotlinx.coroutines.flow.collect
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

    private val _posts =
        MutableStateFlow<List<PostDto>?>(null)

    private var isLoading = false

    init {
        viewModelScope.launch {
            combine(
                _posts,
                barangRepository.getAllBarang(),
                searchQuery
                    .debounce(400)
                    .distinctUntilChanged()
            ) { posts, barang, query ->

                if (posts == null) {
                    PostUiState.Loading
                } else {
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
            }.collect { state ->
                if (!isLoading) {
                    _uiState.value = state
                }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun loadPosts() {
        refreshPosts()
    }

    fun refreshPosts() {
        if (isLoading) return

        viewModelScope.launch {
            isLoading = true

            val previousState = _uiState.value

            if (previousState is PostUiState.Success) {
                _uiState.value = PostUiState.Refreshing(
                    posts = previousState.posts,
                    totalBarang = previousState.totalBarang
                )
            } else {
                _uiState.value = PostUiState.Loading
            }

            try {
                val result = repository.refreshPosts()
                _posts.value = result
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = PostUiState.Error(
                    e.message ?: "Gagal memuat data. Periksa koneksi internet."
                )
            } finally {
                isLoading = false
            }
        }
    }
}
