package com.example.profilmahasiswa.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profilmahasiswa.ui.theme.ProfilMahasiswaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DataNilaiScreen(
    nama: String = "Ahmad Fauzi Rahman",
    nim: String = "20210001",
    semester: String = "6",
    onBackClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Transkrip Nilai",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "Informasi Mahasiswa",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text("Nama", modifier = Modifier.weight(1f), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Text(": $nama", modifier = Modifier.weight(2f), fontSize = 14.sp)
                    }
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text("NIM", modifier = Modifier.weight(1f), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Text(": $nim", modifier = Modifier.weight(2f), fontSize = 14.sp)
                    }
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text("Semester", modifier = Modifier.weight(1f), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Text(": $semester", modifier = Modifier.weight(2f), fontSize = 14.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Daftar Nilai Akademik",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Tabel Nilai
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Header Tabel
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.secondaryContainer)
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Mata Kuliah", modifier = Modifier.weight(3f), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(text = "Angka", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 14.sp, textAlign = TextAlign.Center)
                        Text(text = "Huruf", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 14.sp, textAlign = TextAlign.Center)
                    }

                    // Data Nilai
                    val daftarNilai = listOf(
                        Triple("Pemrograman Mobile", "4.0", "A"),
                        Triple("Pemrograman Web", "3.7", "A-"),
                        Triple("Kecerdasan Buatan", "3.3", "B+"),
                        Triple("Etika Profesi", "4.0", "A"),
                        Triple("Manajemen Proyek", "3.0", "B"),
                        Triple("Analisis Algoritma", "2.3", "C+")
                    )

                    daftarNilai.forEachIndexed { index, (matkul, angka, huruf) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(if (index % 2 == 0) Color.Transparent else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = matkul, modifier = Modifier.weight(3f), fontSize = 14.sp)
                            Text(text = angka, modifier = Modifier.weight(1f), fontSize = 14.sp, textAlign = TextAlign.Center)
                            Text(
                                text = huruf, 
                                modifier = Modifier.weight(1f), 
                                fontSize = 14.sp, 
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Bold,
                                color = when {
                                    huruf.startsWith("A") -> Color(0xFF2E7D32)
                                    huruf.startsWith("B") -> Color(0xFF1976D2)
                                    else -> Color(0xFFD32F2F)
                                }
                            )
                        }
                        if (index < daftarNilai.size - 1) {
                            HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Ringkasan IPK
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Indeks Prestasi Semester (IPS)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("3.55", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DataNilaiScreenPreview() {
    ProfilMahasiswaTheme {
        DataNilaiScreen()
    }
}
