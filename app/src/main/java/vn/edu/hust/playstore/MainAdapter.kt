package vn.edu.hust.playstore

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainAdapter(private val items: List<HomeItem>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_TITLE = 1
        const val TYPE_VERTICAL_APP = 2
        const val TYPE_HORIZONTAL_LIST = 3
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is HomeItem.Title -> TYPE_TITLE
            is HomeItem.VerticalApp -> TYPE_VERTICAL_APP
            is HomeItem.HorizontalList -> TYPE_HORIZONTAL_LIST
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_TITLE -> {
                val view = inflater.inflate(R.layout.item_section_title, parent, false)
                TitleViewHolder(view)
            }
            TYPE_VERTICAL_APP -> {
                val view = inflater.inflate(R.layout.item_app_vertical, parent, false)
                VerticalViewHolder(view)
            }
            else -> { // TYPE_HORIZONTAL_LIST
                val view = inflater.inflate(R.layout.item_horizontal_container, parent, false)
                HorizontalContainerViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is HomeItem.Title -> (holder as TitleViewHolder).bind(item)
            is HomeItem.VerticalApp -> (holder as VerticalViewHolder).bind(item)
            is HomeItem.HorizontalList -> (holder as HorizontalContainerViewHolder).bind(item)
        }
    }

    override fun getItemCount(): Int = items.size

    class TitleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvSectionTitle)
        fun bind(item: HomeItem.Title) {
            tvTitle.text = item.title
        }
    }

    class VerticalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvAppName)
        private val tvInfo: TextView = itemView.findViewById(R.id.tvAppInfo)
        private val imgIcon: ImageView = itemView.findViewById(R.id.imgAppIcon)

        @SuppressLint("SetTextI18n")
        fun bind(item: HomeItem.VerticalApp) {
            tvName.text = item.app.name
            tvInfo.text = "${item.app.category} • ${item.app.rating}"
            imgIcon.setImageResource(item.app.imageRes)
        }
    }

    class HorizontalContainerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val recyclerView: RecyclerView = itemView.findViewById(R.id.rvHorizontalInner)

        fun bind(item: HomeItem.HorizontalList) {
            recyclerView.layoutManager = LinearLayoutManager(itemView.context, LinearLayoutManager.HORIZONTAL, false)
            recyclerView.adapter = HorizontalAdapter(item.apps)
        }
    }
}