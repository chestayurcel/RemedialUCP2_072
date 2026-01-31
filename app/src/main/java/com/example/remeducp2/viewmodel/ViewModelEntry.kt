package com.example.remeducp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remeducp2.repositori.RepositoriPerpustakaan
import com.example.remeducp2.room.Buku
import kotlinx.coroutines.launch

class ViewModelEntry(private val repositori: RepositoriPerpustakaan) : ViewModel() {
    var uiStateEntry by mutableStateOf(DetailBuku())
        private set

    fun updateUiState(detailBuku: DetailBuku) {
        uiStateEntry = detailBuku
    }

    fun saveBuku() {
        if (validasiInput()) {
            viewModelScope.launch {
                repositori.insertBuku(uiStateEntry.toBuku())
            }
        }
    }

    private fun validasiInput(uiState: DetailBuku = uiStateEntry): Boolean {
        return with(uiState) {
            idBuku.isNotBlank() && judul.isNotBlank() && pengarang.isNotBlank() && status.isNotBlank()
        }
    }
}

data class DetailBuku(
    val idBuku: String = "",
    val judul: String = "",
    val pengarang: String = "",
    val status: String = "",
    val kategoriId: Int? = null
)

fun DetailBuku.toBuku(): Buku = Buku(
    idBuku = idBuku,
    judul = judul,
    pengarang = pengarang,
    status = status,
    kategoriId = kategoriId,
    isDeleted = false
)

fun Buku.toDetailBuku(): DetailBuku = DetailBuku(
    idBuku = idBuku,
    judul = judul,
    pengarang = pengarang,
    status = status,
    kategoriId = kategoriId
)