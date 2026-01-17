package com.rozhak.tembangrindu

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.rozhak.tembangrindu.databinding.ItemRowSongBinding

/**
 * ListSongAdapter adalah adapter untuk mengelola tampilan daftar lagu pada RecyclerView.
 * * Kelas ini berfungsi untuk:
 * - Menghubungkan data koleksi Song ke dalam view item_row_song.
 * - Mengatur tampilan gambar menggunakan library Glide.
 * - Menangani event klik melalui interface OnItemClickCallback.
 *
 * @param listSong Daftar objek Song yang akan ditampilkan.
 */
class ListSongAdapter(private val listSong: ArrayList<Song>) : RecyclerView.Adapter<ListSongAdapter.ListViewHolder>() {
    private lateinit var onItemClickCallback: OnItemClickCallback

    /**
     * Mengatur callback untuk menangani interaksi klik pada item dari Activity.
     *
     * @param onItemClickCallback Implementasi dari interface klik.
     */
    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    /**
     * ViewHolder yang memegang referensi view untuk setiap baris item menggunakan ViewBinding.
     *
     * @property binding Referensi ViewBinding untuk akses widget di layout item_row_song.
     */
    class ListViewHolder(var binding: ItemRowSongBinding) : RecyclerView.ViewHolder(binding.root)

    /**
     * Membuat ViewHolder baru dengan meng-inflate layout item_row_song.
     *
     * @param parent ViewGroup induk tempat view baru akan ditambahkan.
     * @param viewType Jenis view (tidak digunakan).
     * @return ListViewHolder yang berisi binding layout.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemRowSongBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListViewHolder(binding)
    }

    /**
     * Menghubungkan data Song ke komponen UI pada posisi tertentu.
     *
     * @param holder ViewHolder yang akan diisi datanya.
     * @param position Posisi item dalam daftar data.
     */
    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (name, description, story, photo) = listSong[position]

        Glide.with(holder.itemView.context)
            .load(photo)
            .into(holder.binding.imgItemPhoto)

        holder.binding.tvItemName.text = name
        holder.binding.tvItemDescription.text = description

        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(listSong[holder.adapterPosition])
        }
    }

    /**
     * Mendapatkan total jumlah item dalam daftar.
     *
     * @return Jumlah data dalam listSong.
     */
    override fun getItemCount(): Int = listSong.size

    /**
     * Interface untuk komunikasi event klik dari Adapter ke MainActivity.
     */
    interface OnItemClickCallback {
        /**
         * Dipanggil saat sebuah item lagu diklik.
         *
         * @param data Objek Song yang diklik.
         */
        fun onItemClicked(data: Song)
    }
}