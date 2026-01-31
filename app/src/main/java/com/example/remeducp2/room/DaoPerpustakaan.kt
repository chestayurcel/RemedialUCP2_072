package com.example.remeducp2.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface DaoPerpustakaan {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBuku(buku: Buku)

    @Update
    suspend fun updateBuku(buku: Buku)

    @Query("SELECT * FROM buku WHERE isDeleted = 0 ORDER BY judul ASC")
    fun getAllBuku(): Flow<List<Buku>>

    @Query("SELECT * FROM buku WHERE idBuku = :id")
    fun getBukuById(id: String): Flow<Buku>

    @Query("UPDATE buku SET isDeleted = 1 WHERE idBuku = :id")
    suspend fun deleteBuku(id: String)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertKategori(kategori: Kategori)

    @Query("SELECT * FROM kategori WHERE isDeleted = 0")
    fun getAllKategori(): Flow<List<Kategori>>

    @Query("UPDATE kategori SET isDeleted = 1 WHERE id = :id")
    suspend fun softDeleteKategori(id: Int)

    @Query("UPDATE buku SET isDeleted = 1 WHERE kategoriId = :kategoriId")
    suspend fun softDeleteBukuByKategori(kategoriId: Int)

    @Query("UPDATE buku SET kategoriId = NULL WHERE kategoriId = :kategoriId")
    suspend fun lepasKategoriBuku(kategoriId: Int)

    @Query("SELECT COUNT(*) FROM buku WHERE kategoriId = :kategoriId AND status = 'Dipinjam' AND isDeleted = 0")
    suspend fun countBukuDipinjamInKategori(kategoriId: Int): Int
}