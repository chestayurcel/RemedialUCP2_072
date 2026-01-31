package com.example.remeducp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remeducp2.repositori.RepositoriPerpustakaan
import com.example.remeducp2.view.route.DestinasiUpdate
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ViewModelUpdate(
    savedStateHandle: SavedStateHandle,
    private val repositori: RepositoriPerpustakaan
) : ViewModel() {

    private val idBuku: String = checkNotNull(savedStateHandle[DestinasiUpdate.idBuku])

    var uiState by mutableStateOf(DetailBuku())
        private set

    init {
        viewModelScope.launch {
            uiState = repositori.getBukuById(idBuku)
                .filterNotNull()
                .first()
                .toDetailBuku()
        }
    }

    fun updateUiState(detailBuku: DetailBuku) {
        uiState = detailBuku
    }

    fun updateBuku() {
        viewModelScope.launch {
            repositori.updateBuku(uiState.toBuku())
        }
    }
}