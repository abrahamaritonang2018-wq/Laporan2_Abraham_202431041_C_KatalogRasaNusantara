package com.example.laporan2_abraham_202431041_c.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.laporan2_abraham_202431041_c.R
import com.example.laporan2_abraham_202431041_c.databinding.ActivityMainBinding
import com.example.laporan2_abraham_202431041_c.fragment.DetailFragment
import com.example.laporan2_abraham_202431041_c.fragment.HomeFragment
import com.example.laporan2_abraham_202431041_c.fragment.ProfileFragment
import com.example.laporan2_abraham_202431041_c.model.KulinerItem

class MainActivity : AppCompatActivity(), HomeFragment.OnKulinerSelectedListener {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment(), addToBackStack = false)
        }

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment(), addToBackStack = false)
                    true
                }
                R.id.nav_profile -> {
                    replaceFragment(ProfileFragment(), addToBackStack = false)
                    true
                }
                else -> false
            }
        }
    }

    override fun onKulinerSelected(item: KulinerItem) {
        val detailFragment = DetailFragment.newInstance(item)
        replaceFragment(detailFragment, addToBackStack = true)
    }

    private fun replaceFragment(fragment: Fragment, addToBackStack: Boolean) {
        val transaction = supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, fragment)
        if (addToBackStack) {
            transaction.addToBackStack(null)
        }
        transaction.commit()
    }
}