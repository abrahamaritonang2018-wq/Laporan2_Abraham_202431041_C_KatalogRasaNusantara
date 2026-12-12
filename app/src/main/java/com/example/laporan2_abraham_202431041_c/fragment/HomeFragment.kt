package com.example.laporan2_abraham_202431041_c.fragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laporan2_abraham_202431041_c.R
import com.example.laporan2_abraham_202431041_c.adapter.KulinerAdapter
import com.example.laporan2_abraham_202431041_c.databinding.FragmentHomeBinding
import com.example.laporan2_abraham_202431041_c.model.KulinerItem

class HomeFragment : Fragment() {

    interface OnKulinerSelectedListener {
        fun onKulinerSelected(item: KulinerItem)
    }

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private var listener: OnKulinerSelectedListener? = null
    private var isGridLayout = false

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnKulinerSelectedListener) {
            listener = context
        } else {
            throw ClassCastException("$context must implement OnKulinerSelectedListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val daftarKuliner = createDummyKuliner()
        val adapter = KulinerAdapter(daftarKuliner) { selectedItem ->
            listener?.onKulinerSelected(selectedItem)
        }

        binding.rvKuliner.layoutManager = LinearLayoutManager(requireContext())
        binding.rvKuliner.adapter = adapter
        updateToggleButtonText()

        binding.btnToggleLayout.setOnClickListener {
            isGridLayout = !isGridLayout
            binding.rvKuliner.layoutManager = if (isGridLayout) {
                GridLayoutManager(requireContext(), 2)
            } else {
                LinearLayoutManager(requireContext())
            }
            updateToggleButtonText()
        }
    }

    private fun updateToggleButtonText() {
        binding.btnToggleLayout.text = if (isGridLayout) {
            getString(R.string.btn_toggle_layout_list)
        } else {
            getString(R.string.btn_toggle_layout_grid)
        }
    }

    private fun createDummyKuliner(): List<KulinerItem> = listOf(
        KulinerItem(
            id = 1,
            nama = getString(R.string.item_1_nama),
            deskripsiSingkat = getString(R.string.item_1_singkat),
            kategori = getString(R.string.item_1_kategori),
            harga = getString(R.string.item_1_harga),
            deskripsiLengkap = getString(R.string.item_1_deskripsi),
            gambarResId = R.drawable.rendang
        ),
        KulinerItem(
            id = 2,
            nama = getString(R.string.item_2_nama),
            deskripsiSingkat = getString(R.string.item_2_singkat),
            kategori = getString(R.string.item_2_kategori),
            harga = getString(R.string.item_2_harga),
            deskripsiLengkap = getString(R.string.item_2_deskripsi),
            gambarResId = R.drawable.sate
        ),
        KulinerItem(
            id = 3,
            nama = getString(R.string.item_3_nama),
            deskripsiSingkat = getString(R.string.item_3_singkat),
            kategori = getString(R.string.item_3_kategori),
            harga = getString(R.string.item_3_harga),
            deskripsiLengkap = getString(R.string.item_3_deskripsi),
            gambarResId = R.drawable.gudeg
        ),
        KulinerItem(
            id = 4,
            nama = getString(R.string.item_4_nama),
            deskripsiSingkat = getString(R.string.item_4_singkat),
            kategori = getString(R.string.item_4_kategori),
            harga = getString(R.string.item_4_harga),
            deskripsiLengkap = getString(R.string.item_4_deskripsi),
            gambarResId = R.drawable.soto
        ),
        KulinerItem(
            id = 5,
            nama = getString(R.string.item_5_nama),
            deskripsiSingkat = getString(R.string.item_5_singkat),
            kategori = getString(R.string.item_5_kategori),
            harga = getString(R.string.item_5_harga),
            deskripsiLengkap = getString(R.string.item_5_deskripsi),
            gambarResId = R.drawable.pempek
        ),
        KulinerItem(
            id = 6,
            nama = getString(R.string.item_6_nama),
            deskripsiSingkat = getString(R.string.item_6_singkat),
            kategori = getString(R.string.item_6_kategori),
            harga = getString(R.string.item_6_harga),
            deskripsiLengkap = getString(R.string.item_6_deskripsi),
            gambarResId = R.drawable.rawon
        ),
        KulinerItem(
            id = 7,
            nama = getString(R.string.item_7_nama),
            deskripsiSingkat = getString(R.string.item_7_singkat),
            kategori = getString(R.string.item_7_kategori),
            harga = getString(R.string.item_7_harga),
            deskripsiLengkap = getString(R.string.item_7_deskripsi),
            gambarResId = R.drawable.nasi
        ),
        KulinerItem(
            id = 8,
            nama = getString(R.string.item_8_nama),
            deskripsiSingkat = getString(R.string.item_8_singkat),
            kategori = getString(R.string.item_8_kategori),
            harga = getString(R.string.item_8_harga),
            deskripsiLengkap = getString(R.string.item_8_deskripsi),
            gambarResId = R.drawable.ayam
        )
    )

    override fun onDetach() {
        super.onDetach()
        listener = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}