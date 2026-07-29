package com.example.profilmahasiswa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.profilmahasiswa.screens.DataNilaiScreen
import com.example.profilmahasiswa.screens.ProfileEditScreen
import com.example.profilmahasiswa.screens.ProfileScreen
import com.example.profilmahasiswa.ui.theme.ProfilMahasiswaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProfilMahasiswaTheme {
                // State untuk data profil (Hoisted State)
                var nama by remember { mutableStateOf("Risqullah Fani Fadhilrif'at") }
                var nim by remember { mutableStateOf("22083000044") }
                var email by remember { mutableStateOf("fanifadhil@student.ac.id") }
                var telepon by remember { mutableStateOf("+62 812-3456-7890") }
                var alamat by remember { mutableStateOf("Malang, Jawa Timur") }
                var semester by remember { mutableStateOf("6") }
                var profileImageUri by remember { mutableStateOf<android.net.Uri?>(null) }

                // State untuk navigasi sederhana
                var currentScreen by remember { mutableStateOf("profile") }

                when (currentScreen) {
                    "profile" -> ProfileScreen(
                        nama = nama,
                        nim = nim,
                        semester = semester,
                        email = email,
                        telepon = telepon,
                        alamat = alamat,
                        profileImageUri = profileImageUri,
                        onEditClick = { currentScreen = "edit" },
                        onViewGradesClick = { currentScreen = "grades" }
                    )
                    "edit" -> ProfileEditScreen(
                        nama = nama,
                        nim = nim,
                        semester = semester,
                        email = email,
                        telepon = telepon,
                        alamat = alamat,
                        profileImageUri = profileImageUri,
                        onSaveClick = { newEmail, newTelepon, newAlamat, newUri ->
                            email = newEmail
                            telepon = newTelepon
                            alamat = newAlamat
                            profileImageUri = newUri
                            currentScreen = "profile"
                        },
                        onBackClick = { currentScreen = "profile" }
                    )
                    "grades" -> DataNilaiScreen(
                        nama = nama,
                        nim = nim,
                        semester = semester,
                        onBackClick = { currentScreen = "profile" }
                    )
                }
            }
        }
    }
}
