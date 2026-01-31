package com.example.remeducp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remeducp2.repositori.RepositoriPerpustakaan
import com.example.remeducp2.room.Buku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ViewModelBuku(private val repositori: RepositoriPerpustakaan) : ViewModel() {
    val uiStateBuku: StateFlow<List<Buku>> = repositori.getAllBuku()
        .catch {
            emit(emptyList())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun deleteKategori(idKategori: Int, hapusBuku: Boolean) {
        viewModelScope.launch {
            try {
                repositori.deleteKategori(idKategori, hapusBuku)
            } catch (e: Exception) {
                // Idealnya gunakan Channel/EventFlow untuk kirim pesan error ke UI
                println("Gagal menghapus kategori: ${e.message}")
            }
        }
    }
}