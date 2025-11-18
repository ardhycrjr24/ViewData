package id.ac.smpn8bks.ardiansyah.viewdata

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.ac.smpn8bks.ardiansyah.viewdata.databinding.ActivityDetailBuahBinding

class DetailBuahActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBuahBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBuahBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // terima data
        val namaBuah = intent.getStringExtra("nama_buah")
        val gambarBuah = intent.getIntExtra("gambar_buah", 0)

        // tampilkan data
        binding.tvDetailBuah.text = namaBuah
        binding.imgDetailBuah.setImageResource(gambarBuah)
    }
}
