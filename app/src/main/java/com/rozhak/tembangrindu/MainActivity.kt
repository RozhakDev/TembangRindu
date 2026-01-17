package com.rozhak.tembangrindu

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Toast
import android.view.Menu
import android.view.MenuItem
import androidx.recyclerview.widget.LinearLayoutManager
import com.rozhak.tembangrindu.databinding.ActivityMainBinding

/**
 * MainActivity adalah entry point utama aplikasi Tembang Rindu.
 *
 * Kelas ini bertanggung jawab untuk:
 * - Menampilkan daftar lagu menggunakan RecyclerView.
 * - Menangani interaksi klik pengguna pada setiap item lagu.
 * - Menyediakan navigasi ke halaman About dan Detail.
 *
 * @author Rozhak
 * @property binding Menggunakan ViewBinding untuk akses komponen UI yang type-safe.
 * @property list Menampung data koleksi Song yang akan ditampilkan.
 */
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val list = ArrayList<Song>()

    /**
     * Inisialisasi awal aktivitas.
     * Mengatur ViewBinding, Toolbar, dan memicu proses pemuatan data ke UI.
     *
     * @param savedInstanceState Bundle yang berisi state sebelumnya jika ada.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        binding.rvSongs.setHasFixedSize(true)

        list.addAll(getListSongs())
        showRecyclerList()
    }

    /**
     * Membuat menu opsi di ActionBar.
     *
     * @param menu Objek menu tempat item akan di-inflate.
     * @return Boolean true agar menu ditampilkan.
     */
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    /**
     * Callback yang dipanggil saat salah satu item menu diklik.
     *
     * @param item Item menu yang dipilih oleh pengguna.
     * @return Boolean hasil pemrosesan event.
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.about_page -> {
                val moveIntent = Intent(this@MainActivity, AboutActivity::class.java)
                startActivity(moveIntent)
            }
        }
        return super.onOptionsItemSelected(item)
    }

    /**
     * Mengambil dan memetakan data lagu dari file resource strings.xml.
     *
     * Fungsi ini melakukan:
     * - Pengambilan array data mentah dari resources.
     * - Iterasi untuk pemetaan data ke dalam objek Song.
     * - Pembersihan memori pada TypedArray gambar.
     *
     * @return ArrayList berisi objek Song yang telah dimapping.
     */
    private fun getListSongs(): ArrayList<Song> {
        val dataName = resources.getStringArray(R.array.data_song_titles)
        val dataDescription = resources.getStringArray(R.array.data_song_descriptions)
        val dataStory = resources.getStringArray(R.array.data_song_stories)
        val dataPhoto = resources.obtainTypedArray(R.array.data_song_images)

        val listSong = ArrayList<Song>()

        for (i in dataName.indices) {
            val song = Song(
                dataName[i],
                dataDescription[i],
                dataStory[i],
                dataPhoto.getResourceId(i, -1) // Mengambil ID Resource Gambar
            )
            listSong.add(song)
        }
        // Penting: Selalu recycle TypedArray setelah digunakan untuk mencegah memory leak
        dataPhoto.recycle()

        return listSong
    }

    /**
     * Mengonfigurasi RecyclerView dengan LayoutManager dan Adapter.
     *
     * Menyiapkan tampilan list serta mengatur callback onItemClicked untuk
     * menangani navigasi saat item dipilih.
     */
    private fun showRecyclerList() {
        binding.rvSongs.layoutManager = LinearLayoutManager(this)
        val listSongAdapter = ListSongAdapter(list)
        binding.rvSongs.adapter = listSongAdapter

        listSongAdapter.setOnItemClickCallback(object : ListSongAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Song) {
                showSelectedSong(data)
            }
        })
    }

    /**
     * Menangani aksi saat sebuah lagu dipilih dari daftar.
     *
     * Melakukan tindakan berikut:
     * - Menampilkan pesan Toast konfirmasi pilihan.
     * - Mengirim data Parcelable Song ke DetailActivity.
     *
     * @param song Objek lagu yang dipilih untuk ditampilkan detailnya.
     */
    private fun showSelectedSong(song: Song) {
        Toast.makeText(this, "Kamu memilih: " + song.name, Toast.LENGTH_SHORT).show()

        val moveWithObjectIntent = Intent(this@MainActivity, DetailActivity::class.java)
        moveWithObjectIntent.putExtra(DetailActivity.EXTRA_SONG, song)
        startActivity(moveWithObjectIntent)
    }
}