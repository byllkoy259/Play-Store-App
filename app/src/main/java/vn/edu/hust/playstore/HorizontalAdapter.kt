package vn.edu.hust.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HorizontalAdapter(private val appList: List<AppModel>) :
    RecyclerView.Adapter<HorizontalAdapter.HorizontalViewHolder>() {

    class HorizontalViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCover: ImageView = view.findViewById(R.id.imgBigCover)
        val tvName: TextView = view.findViewById(R.id.tvHorAppName)
        val tvSize: TextView = view.findViewById(R.id.tvHorAppSize)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HorizontalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_horizontal, parent, false)
        return HorizontalViewHolder(view)
    }

    override fun onBindViewHolder(holder: HorizontalViewHolder, position: Int) {
        val app = appList[position]
        holder.tvName.text = app.name
        holder.tvSize.text = app.rating
        holder.imgCover.setImageResource(app.imageRes)
    }

    override fun getItemCount(): Int = appList.size
}