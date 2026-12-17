
package com.example.barangku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.barangku.database.BarangDatabase
import com.example.barangku.data.NetworkModule
import com.example.barangku.data.PostRepository
import com.example.barangku.repository.BarangRepository
import com.example.barangku.repository.UserPreferencesRepository
import com.example.barangku.ui.BarangKuNavGraph
import com.example.barangku.ui.PostViewModel
import com.example.barangku.ui.PostViewModelFactory
import com.example.barangku.ui.theme.BarangKuTheme
import com.example.barangku.viewmodel.BarangKuViewModelFactory
import com.example.barangku.viewmodel.BarangViewModel
import com.example.barangku.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = BarangDatabase.getDatabase(applicationContext)

        val barangRepository = BarangRepository(database.barangDao())
        val preferencesRepository =
            UserPreferencesRepository(applicationContext)

        val factory = BarangKuViewModelFactory(
            barangRepository,
            preferencesRepository
        )

        // ViewModel BarangKu
        val barangViewModel =
            ViewModelProvider(this, factory)
                .get(BarangViewModel::class.java)

        val settingsViewModel =
            ViewModelProvider(this, factory)
                .get(SettingsViewModel::class.java)

        // Repository Retrofit
        val postRepository = PostRepository(NetworkModule.api)

        // Factory Post API
        val postFactory = PostViewModelFactory(
            postRepository,
            barangRepository
        )

        // ViewModel Post API
        val postViewModel =
            ViewModelProvider(this, postFactory)
                .get(PostViewModel::class.java)

        setContent {
            BarangKuTheme {
                val navController = rememberNavController()

                BarangKuNavGraph(
                    navController = navController,
                    barangViewModel = barangViewModel,
                    settingsViewModel = settingsViewModel,
                    postViewModel = postViewModel
                )
            }
        }
    }
}
