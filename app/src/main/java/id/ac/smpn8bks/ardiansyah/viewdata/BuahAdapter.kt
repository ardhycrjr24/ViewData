package id.ac.smpn8bks.ardiansyah.viewdata

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.ac.smpn8bks.ardiansyah.viewdata.databinding.ListItemBinding

class BuahAdapter(
    private val dataBuah: Array<String>,
    private val dataGambar: Array<Int>
) : RecyclerView.Adapter<BuahAdapter.BuahHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuahHolder {
        val binding = ListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BuahHolder(binding)
    }

    override fun onBindViewHolder(holder: BuahHolder, position: Int) {
        holder.binding.tvNamaBuah.text = dataBuah[position]
        holder.binding.imgBuah.setImageResource(dataGambar[position])

        // EVENT KLIK ITEM (langkah 24 modul)
        holder.binding.cardView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailBuahActivity::class.java)
            intent.putExtra("nama_buah", dataBuah[position])
            intent.putExtra("gambar_buah", dataGambar[position])
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = dataBuah.size

    inner class BuahHolder(val binding: ListItemBinding) :
        RecyclerView.ViewHolder(binding.root)
}
