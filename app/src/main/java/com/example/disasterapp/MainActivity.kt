package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //set binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var disaster = generateDummy()
        val adapterDisaster = DisasterAdapter(generateDummy()) { disaster ->
            Toast.makeText(this@MainActivity, "You clicked on${disaster.name}", Toast.LENGTH_SHORT).show()
        }
        with(binding){
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = LinearLayoutManager(this@MainActivity)
            }

        }
    }
    fun generateDummy(): List<Disaster>{
        return listOf(
            Disaster(name = "Hanan", type = "Manusia", location = "Pogung"),
            Disaster(name = "Daffa", type = "Manusia", location = "Pogung"),
            Disaster(name = "banjir", type = "Alam", location = "Kota"),
            Disaster(name = "Tsunami", type = "Alam", location = "Laut"),
            Disaster(name = "Hanan", type = "Manusia", location = "Pogung"),
            Disaster(name = "Daffa", type = "Manusia", location = "Pogung"),
            Disaster(name = "banjir", type = "Alam", location = "Kota"),
            Disaster(name = "Tsunami", type = "Alam", location = "Laut"),            Disaster(name = "Hanan", type = "Manusia", location = "Pogung"),
            Disaster(name = "Daffa", type = "Manusia", location = "Pogung"),
            Disaster(name = "banjir", type = "Alam", location = "Kota"),
            Disaster(name = "Tsunami", type = "Alam", location = "Laut"),            Disaster(name = "Hanan", type = "Manusia", location = "Pogung"),
            Disaster(name = "Daffa", type = "Manusia", location = "Pogung"),
            Disaster(name = "banjir", type = "Alam", location = "Kota"),
            Disaster(name = "Tsunami", type = "Alam", location = "Laut"),            Disaster(name = "Hanan", type = "Manusia", location = "Pogung"),
            Disaster(name = "Daffa", type = "Manusia", location = "Pogung"),
            Disaster(name = "banjir", type = "Alam", location = "Kota"),
            Disaster(name = "Tsunami", type = "Alam", location = "Laut"),            Disaster(name = "Hanan", type = "Manusia", location = "Pogung"),
            Disaster(name = "Daffa", type = "Manusia", location = "Pogung"),
            Disaster(name = "banjir", type = "Alam", location = "Kota"),
            Disaster(name = "Tsunami", type = "Alam", location = "Laut"),            Disaster(name = "Hanan", type = "Manusia", location = "Pogung"),
            Disaster(name = "Daffa", type = "Manusia", location = "Pogung"),
            Disaster(name = "banjir", type = "Alam", location = "Kota"),
            Disaster(name = "Tsunami", type = "Alam", location = "Laut"),
        )

    }
}

