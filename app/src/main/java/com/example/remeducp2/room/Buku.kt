package com.example.remeducp2.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "buku",
    foreignKeys = [
        ForeignKey(
            entity = Kategori::class,
            parentColumns = ["id"],
            childColumns = ["kategoriId"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class Buku(
    @PrimaryKey
    val idBuku: String,
    val judul: String,
    val pengarang: String,
    val status: String,
    val kategoriId: Int? = null,
    val isDeleted: Boolean = false
)