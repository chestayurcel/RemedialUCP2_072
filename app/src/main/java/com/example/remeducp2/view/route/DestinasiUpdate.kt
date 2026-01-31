package com.example.remeducp2.view.route

object DestinasiUpdate : DestinasiNavigasi {
    override val route = "item_update"
    override val titleRes = "Edit Buku"
    const val idBuku = "itemId"
    val routeWithArgs = "$route/{$idBuku}"
}