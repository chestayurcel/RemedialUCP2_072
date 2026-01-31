package com.example.remeducp2.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remeducp2.AplikasiPerpustakaan
import com.example.remeducp2.viewmodel.ViewModelBuku
import com.example.remeducp2.viewmodel.ViewModelDetail
import com.example.remeducp2.viewmodel.ViewModelEntry
import com.example.remeducp2.viewmodel.ViewModelUpdate

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            ViewModelBuku(aplikasiPerpustakaan().repositori)
        }
        initializer {
            ViewModelEntry(aplikasiPerpustakaan().repositori)
        }

        initializer {
            ViewModelDetail(
                createSavedStateHandle(),
                aplikasiPerpustakaan().repositori
            )
        }

        initializer {
            ViewModelUpdate(
                createSavedStateHandle(),
                aplikasiPerpustakaan().repositori
            )
        }
    }
}

fun CreationExtras.aplikasiPerpustakaan(): AplikasiPerpustakaan =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiPerpustakaan)