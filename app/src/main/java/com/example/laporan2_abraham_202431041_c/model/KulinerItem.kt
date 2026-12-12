package com.example.laporan2_abraham_202431041_c.model

import androidx.annotation.DrawableRes

data class KulinerItem(
    val id: Int,
    val nama: String,
    val deskripsiSingkat: String,
    val kategori: String,
    val harga: String,
    val deskripsiLengkap: String,
    @DrawableRes val gambarResId: Int
)
