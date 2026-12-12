package com.example.laporan2_abraham_202431041_c.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.laporan2_abraham_202431041_c.R
import com.example.laporan2_abraham_202431041_c.databinding.FragmentDetailBinding
import com.example.laporan2_abraham_202431041_c.model.KulinerItem

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = arguments
        val nama = args?.getString(ARG_NAMA).orEmpty()
        val kategori = args?.getString(ARG_KATEGORI).orEmpty()
        val harga = args?.getString(ARG_HARGA).orEmpty()
        val deskripsi = args?.getString(ARG_DESKRIPSI).orEmpty()
        val gambarResId = args?.getInt(ARG_GAMBAR_RES_ID, R.mipmap.ic_launcher) ?: R.mipmap.ic_launcher

        binding.ivDetailGambar.setImageResource(gambarResId)
        binding.tvDetailNama.text = nama
        binding.tvDetailKategori.text = kategori
        binding.tvDetailHarga.text = harga
        binding.tvDetailDeskripsi.text = deskripsi
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_NAMA = "arg_nama"
        private const val ARG_KATEGORI = "arg_kategori"
        private const val ARG_HARGA = "arg_harga"
        private const val ARG_DESKRIPSI = "arg_deskripsi"
        private const val ARG_GAMBAR_RES_ID = "arg_gambar_res_id"

        fun newInstance(item: KulinerItem): DetailFragment {
            return DetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_NAMA, item.nama)
                    putString(ARG_KATEGORI, item.kategori)
                    putString(ARG_HARGA, item.harga)
                    putString(ARG_DESKRIPSI, item.deskripsiLengkap)
                    putInt(ARG_GAMBAR_RES_ID, item.gambarResId)
                }
            }
        }
    }
}