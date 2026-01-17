package com.rozhak.tembangrindu

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.rozhak.tembangrindu.databinding.ActivityDetailBinding

/**
 * DetailActivity berfungsi untuk menampilkan informasi mendalam mengenai sebuah lagu.
 *
 * Aktivitas ini menangani:
 * - Penerimaan data objek Song melalui Intent Parcelable.
 * - Penampilan gambar menggunakan library Glide.
 * - Fitur berbagi konten (Share) ke aplikasi lain melalui Implicit Intent.
 * - Navigasi kembali ke halaman sebelumnya.
 *
 * @author Rozhak
 * @property binding Menggunakan ViewBinding untuk akses komponen UI halaman detail.
 */
class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    companion object {
        /**
         * Key konstanta yang digunakan untuk mengirim data Song antar activity.
         */
        const val EXTRA_SONG = "extra_song"
    }

    /**
     * Inisialisasi awal aktivitas detail.
     * Mengatur ViewBinding, Toolbar, pengambilan data Parcelable, serta binding data ke UI.
     *
     * @param savedInstanceState Bundle status instance jika aktivitas dibuat ulang.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarDetail)
        supportActionBar?.title = "Detail Tembang"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val song: Song? = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_SONG, Song::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_SONG)
        }

        if (song != null) {
            binding.tvDetailName.text = song.name
            binding.tvDetailDescription.text = song.description
            binding.tvDetailStory.text = song.story

            Glide.with(this)
                .load(song.photo)
                .into(binding.ivDetailPhoto)

            binding.actionShare.setOnClickListener {
                val shareIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TEXT, "Cerita dari TembangRindu\n\n${song.name}\n\n${song.story}")
                    type = "text/plain"
                }
                startActivity(Intent.createChooser(shareIntent, "Bagikan via:"))
            }
        }
    }

    /**
     * Menangani aksi navigasi ke atas (tombol back di Action Bar).
     *
     * @return Boolean true untuk mengonfirmasi navigasi telah ditangani.
     */
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}