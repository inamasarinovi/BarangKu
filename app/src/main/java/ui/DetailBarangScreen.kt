
package com.example.barangku.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.barangku.viewmodel.BarangViewModel

private val DetailPinkBackground = Color(0xFFFFF7F8)
private val DetailPinkPrimary = Color(0xFFD98296)
private val DetailPinkSoft = Color(0xFFFCE8ED)
private val DetailTextDark = Color(0xFF383238)
private val DetailTextGray = Color(0xFF888087)

@Composable
fun DetailBarangScreen(
    barangId: Int,
    viewModel: BarangViewModel,
    onEdit: (Int) -> Unit,
    onKembali: () -> Unit,
    onHapusSelesai: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val barang = uiState.daftarBarang.find {
        it.id == barangId
    }

    var tampilkanDialogHapus by remember {
        mutableStateOf(false)
    }

    if (barang == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DetailPinkBackground)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Barang tidak ditemukan.",
                color = DetailTextDark,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            Button(
                onClick = onKembali,
                colors = ButtonDefaults.buttonColors(
                    containerColor = DetailPinkPrimary
                )
            ) {
                Text("Kembali")
            }
        }

        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DetailPinkBackground)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Judul Halaman
        Text(
            text = "Detail Barang",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = DetailTextDark
        )

        // Informasi Barang
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Nama Barang",
                        color = DetailTextGray,
                        fontSize = 13.sp
                    )

                    Text(
                        text = barang.namaBarang,
                        color = DetailTextDark,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                HorizontalDivider(color = DetailPinkSoft)

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Lokasi Penyimpanan",
                        color = DetailTextGray,
                        fontSize = 13.sp
                    )

                    Text(
                        text = barang.lokasiSimpan,
                        color = DetailTextDark,
                        fontSize = 15.sp
                    )
                }

                HorizontalDivider(color = DetailPinkSoft)

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Keterangan",
                        color = DetailTextGray,
                        fontSize = 13.sp
                    )

                    Text(
                        text = barang.keterangan,
                        color = DetailTextDark,
                        fontSize = 15.sp
                    )
                }

                HorizontalDivider(color = DetailPinkSoft)

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Status Barang",
                        color = DetailTextGray,
                        fontSize = 13.sp
                    )

                    Text(
                        text = if (barang.tersedia) {
                            "Tersedia"
                        } else {
                            "Tidak tersedia"
                        },
                        color = DetailPinkPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Tombol Ubah Status
        Button(
            onClick = {
                viewModel.ubahStatus(
                    barang.id,
                    !barang.tersedia
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = DetailPinkPrimary,
                contentColor = Color.White
            )
        ) {
            Text(
                text = if (barang.tersedia) {
                    "Tandai Tidak Tersedia"
                } else {
                    "Tandai Tersedia"
                },
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        // Tombol Edit
        OutlinedButton(
            onClick = {
                onEdit(barang.id)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = DetailPinkPrimary
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                DetailPinkPrimary
            )
        ) {
            Text(
                text = "Edit Barang",
                fontSize = 14.sp
            )
        }

        // Tombol Hapus
        OutlinedButton(
            onClick = {
                tampilkanDialogHapus = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = DetailPinkPrimary
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                DetailPinkPrimary
            )
        ) {
            Text(
                text = "Hapus Barang",
                fontSize = 14.sp
            )
        }

        // Tombol Kembali
        TextButton(
            onClick = onKembali,
            colors = ButtonDefaults.textButtonColors(
                contentColor = DetailPinkPrimary
            )
        ) {
            Text(
                text = "Kembali",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }

    // Dialog Konfirmasi Hapus
    if (tampilkanDialogHapus) {
        AlertDialog(
            onDismissRequest = {
                tampilkanDialogHapus = false
            },
            containerColor = DetailPinkBackground,
            titleContentColor = DetailTextDark,
            textContentColor = DetailTextGray,
            title = {
                Text(
                    text = "Hapus Barang?",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Apakah kamu yakin ingin menghapus barang ini?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.hapusBarang(barang)
                        tampilkanDialogHapus = false
                        onHapusSelesai()
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = DetailPinkPrimary
                    )
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilkanDialogHapus = false
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = DetailTextGray
                    )
                ) {
                    Text("Batal")
                }
            }
        )
    }
}
