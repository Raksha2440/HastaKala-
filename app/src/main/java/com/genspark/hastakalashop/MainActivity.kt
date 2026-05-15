package com.genspark.hastakalashop

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.genspark.hastakalashop.databinding.ActivityMainBinding
import com.genspark.hastakalashop.ui.catalog.CatalogFragment
import com.genspark.hastakalashop.ui.dashboard.DashboardFragment
import com.genspark.hastakalashop.ui.home.HomeFragment
import com.genspark.hastakalashop.ui.income.IncomeFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        requestNotificationPermissionIfNeeded()

        if (savedInstanceState == null) {
            switchFragment(HomeFragment())
            binding.bottomNavigation.selectedItemId = R.id.menu_home
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> switchFragment(HomeFragment())
                R.id.menu_dashboard -> switchFragment(DashboardFragment())
                R.id.menu_income -> switchFragment(IncomeFragment())
                R.id.menu_catalog -> switchFragment(CatalogFragment())
            }
            true
        }
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    private fun switchFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
