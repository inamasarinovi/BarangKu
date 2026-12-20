
package com.example.barangku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.barangku.data.PostDto

@Composable
fun PostRoute(
    viewModel: PostViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {

        Button(
            onClick = onBack,
            modifier = Modifier
                .padding(12.dp)
                .height(34.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD98296),
                contentColor = Color.White
            ),
            contentPadding = PaddingValues(
                horizontal = 14.dp,
                vertical = 0.dp
            )
        ) {
            Text(
                text = "Kembali",
                fontSize = 12.sp
            )
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = viewModel::onSearchQueryChange,
            label = { Text("Cari judul post") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            singleLine = true
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            when (val value = state) {

                PostUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is PostUiState.Refreshing -> {
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "Memperbarui data...",
                            modifier = Modifier.padding(12.dp)
                        )

                        CircularProgressIndicator(
                            modifier = Modifier.padding(12.dp)
                        )

                        PostList(posts = value.posts)
                    }
                }

                PostUiState.Empty -> {
                    Text("Data kosong")
                }

                is PostUiState.Error -> {
                    ErrorView(
                        message = value.message,
                        onRetry = viewModel::refreshPosts
                    )
                }

                is PostUiState.Success -> {
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "Total barang tersimpan: ${value.totalBarang}",
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )

                        PostList(posts = value.posts)
                    }
                }
            }
        }
    }
}

@Composable
fun ErrorView(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Gagal Memuat Data",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = message,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD98296)
            )
        ) {
            Text("Coba Lagi")
        }
    }
}

@Composable
fun PostList(posts: List<PostDto>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(
            items = posts,
            key = { post -> post.id }
        ) { post ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    )
            ) {
                ListItem(
                    headlineContent = {
                        Text(post.title)
                    },
                    supportingContent = {
                        Text(post.body)
                    }
                )
            }
        }
    }
}
