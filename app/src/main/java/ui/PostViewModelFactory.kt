
package com.example.barangku.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.barangku.data.PostRepository
import com.example.barangku.repository.BarangRepository

class PostViewModelFactory(
    private val repository: PostRepository,
    private val barangRepository: BarangRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(PostViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PostViewModel(
                repository,
                barangRepository
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
