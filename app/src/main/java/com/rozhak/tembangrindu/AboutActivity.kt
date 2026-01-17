package com.rozhak.tembangrindu

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rozhak.tembangrindu.databinding.ActivityAboutBinding

/**
 * AboutActivity adalah halaman yang menampilkan informasi profil pengembang.
 * * Aktivitas ini memiliki fungsi untuk:
 * - Menampilkan identitas pembuat aplikasi.
 * - Menyediakan tombol kembali (Up Navigation) ke halaman utama.
 *
 * @author Rozhak
 * @property binding Menggunakan ViewBinding untuk akses komponen UI Activity About.
 */
class AboutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAboutBinding

    /**
     * Inisialisasi awal halaman About.
     * Mengatur layout melalui ViewBinding dan mengonfigurasi ActionBar.
     *
     * @param savedInstanceState Bundle status instance jika aktivitas dibuat ulang.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarAbout)
        supportActionBar?.title = "About Me"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    /**
     * Menangani aksi ketika tombol kembali pada ActionBar ditekan.
     * * Menggunakan onBackPressedDispatcher untuk memastikan perilaku navigasi
     * yang konsisten dengan sistem Android terbaru.
     *
     * @return Boolean true untuk mengonfirmasi navigasi telah ditangani.
     */
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}