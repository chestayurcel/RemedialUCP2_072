package com.example.remeducp2.repositori

import androidx.room.withTransaction
import com.example.remeducp2.room.Buku
import com.example.remeducp2.room.DatabasePerpustakaan
import com.example.remeducp2.room.Kategori
import kotlinx.coroutines.flow.Flow

class RepositoriPerpustakaan(private val db: DatabasePerpustakaan) {
    private val dao = db.daoPerpustakaan()

    suspend fun insertBuku(buku: Buku) {
        dao.insertBuku(buku)
    }

    suspend fun updateBuku(buku: Buku) {
        dao.updateBuku(buku)
    }

    suspend fun deleteBuku(idBuku: String) {
        dao.deleteBuku(idBuku)
    }

    fun getAllBuku(): Flow<List<Buku>> = dao.getAllBuku()

    fun getBukuById(idBuku: String): Flow<Buku> = dao.getBukuById(idBuku)

    suspend fun insertKategori(kategori: Kategori) {
        dao.insertKategori(kategori)
    }

    fun getAllKategori(): Flow<List<Kategori>> = dao.getAllKategori()

    suspend fun deleteKategori(idKategori: Int, hapusBukuPermanen: Boolean) {
        db.withTransaction {
            val jumlahDipinjam = dao.countBukuDipinjamInKategori(idKategori)

            if (jumlahDipinjam > 0) {
                throw IllegalStateException("Gagal Menghapus, Masih ada $jumlahDipinjam buku yang sedang dipinjam dalam kategori ini.")
            }

            if (hapusBukuPermanen) {
                dao.softDeleteBukuByKategori(idKategori)
            } else {
                dao.lepasKategoriBuku(idKategori)
            }

            dao.softDeleteKategori(idKategori)
        }
    }
}