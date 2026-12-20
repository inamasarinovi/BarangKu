# BarangKu

Barangku adalah aplikasi Android sederhana untuk membantu pengguna mencatat dan mengelola barang beserta lokasi penyimpanannya. Aplikasi ini dikembangkan menggunakan Kotlin dan Jetpack Compose.

## Fitur Aplikasi
1. Daftar Barang: menampilkan daftar barang yang tersimpan
2. Detail Barang: menampilkan informasi lengkap barang
3. Tambah dan Edit Barang: menambahkan barang baru atau mengubah informasi barang
4. Hapus Barang: menghapus data barang
5. Status Ketersediaan: mengubah status ketersediaan barang
6. Pengaturan Tampilan: mengaktifkan atau menonaktifkan mode tampilan ringkas
7. REST API dengan Retrofit: mengambil dan menampilkan data post dari JSONPlaceholder
8. Reactive Search: melakukan pencarian post berdasarkan judul secara otomatis ketika pengguna mengetik
9. Pengelolaan Data dengan Flow dan StateFlow: mengelola perubahan data dan memprbarui tampilan aplikasi secara reaktif
10. Refresh Data: memuat ulang data dari REST API
11. Penanganan Loading dan Error: menampilkan kondisi saat data sedang dimuat, berhasi ditampilkan, kosong, atau mengalami kesalahan, serta menyediakan fitur coba lagi

## Teknologi yang Digunakan
- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- Room Database
- DataStore
- Retrofit
- Gson
- ViewModel
- Coroutines
- Flow
- StateFlow
- JSONPlaceholder API

## Sumber API
Aplikasi menggunakan JSONPlaceholder sebagai layanan REST API untuk keperluan pengujian.
Endpoint:
https://jsonplaceholder.typicode.com/posts

# Repository
Source code dapat dilihat melalui repository GitHub berikut:
https://github.com/inamsarinovi/BarangKu.git
