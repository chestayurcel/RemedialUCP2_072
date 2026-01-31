package com.example.remeducp2.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remeducp2.repositori.RepositoriPerpustakaan
import com.example.remeducp2.view.route.DestinasiDetail
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ViewModelDetail(
    savedStateHandle: SavedStateHandle,
    private val repositori: RepositoriPerpustakaan
) : ViewModel() {

    private val idBuku: String = checkNotNull(savedStateHandle[DestinasiDetail.idBuku])

    val uiState: StateFlow<DetailUiState> = repositori.getBukuById(idBuku)
        .filterNotNull()
        .map { DetailUiState(detailBuku = it.toDetailBuku()) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState()
        )

    fun deleteBuku() {
        viewModelScope.launch {
            repositori.deleteBuku(idBuku)
        }
    }
}

data class DetailUiState(
    val detailBuku: DetailBuku = DetailBuku()
)