package id.ac.smpn8bks.ardiansyah.viewdata

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import id.ac.smpn8bks.ardiansyah.viewdata.databinding.ActivityListViewBinding

class ListViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data jurusan dari strings.xml
        val dataJurusan = resources.getStringArray(R.array.jurusan)

        // Buat adapter bawaan
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            dataJurusan
        )

        // Pasang ke ListView
        binding.lvData.adapter = adapter
    }
}
