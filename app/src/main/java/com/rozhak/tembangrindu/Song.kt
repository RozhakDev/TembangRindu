package com.rozhak.tembangrindu

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Song adalah model data representasi lagu yang mendukung Parcelable.
 *
 * Model ini digunakan untuk:
 * - Menyimpan informasi dasar lagu seperti judul, deskripsi, dan narasi.
 * - Membawa data antar Activity menggunakan Intent secara efisien melalui Parcelize.
 *
 * @property name Judul dari lagu tersebut.
 * @property description Ringkasan atau deskripsi pendek mengenai lagu.
 * @property story Narasi atau cerita lengkap yang akan ditampilkan pada halaman detail.
 * @property photo ID Resource gambar dari direktori drawable untuk sampul lagu.
 */
@Parcelize
data class Song(
    val name: String,
    val description: String,
    val story: String,
    val photo: Int
) : Parcelable