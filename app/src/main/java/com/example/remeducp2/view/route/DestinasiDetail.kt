package com.example.remeducp2.view.route

object DestinasiDetail : DestinasiNavigasi {
    override val route = "item_details"
    override val titleRes = "Detail Buku"
    const val idBuku = "itemId"
    val routeWithArgs = "$route/{$idBuku}"
}