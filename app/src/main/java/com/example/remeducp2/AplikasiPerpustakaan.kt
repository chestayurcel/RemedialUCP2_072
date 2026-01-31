package com.example.remeducp2

import android.app.Application
import com.example.remeducp2.repositori.RepositoriPerpustakaan
import com.example.remeducp2.room.DatabasePerpustakaan

class AplikasiPerpustakaan : Application() {
    val database by lazy { DatabasePerpustakaan.getDatabase(this) }

    val repositori by lazy { RepositoriPerpustakaan(database) }
}