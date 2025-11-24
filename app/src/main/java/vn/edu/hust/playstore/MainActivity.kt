package vn.edu.hust.playstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvMain: RecyclerView = findViewById(R.id.rvMain)

        val items = mutableListOf<HomeItem>()

        items.add(HomeItem.Title("Suggested for you"))
        items.add(HomeItem.VerticalApp(AppModel("Mech Arena", "Action", "4.8 ★", R.mipmap.ic_launcher)))
        items.add(HomeItem.VerticalApp(AppModel("Top War", "Strategy", "4.5 ★", R.mipmap.ic_launcher)))
        items.add(HomeItem.VerticalApp(AppModel("Genshin Impact", "Adventure", "4.7 ★", R.mipmap.ic_launcher)))

        items.add(HomeItem.Title("Recommended for you"))

        val horizontalApps = listOf(
            AppModel("Instagram", "Social", "56 MB", R.mipmap.ic_launcher),
            AppModel("TikTok", "Video", "80 MB", R.mipmap.ic_launcher),
            AppModel("CapCut", "Editor", "90 MB", R.mipmap.ic_launcher),
            AppModel("Facebook", "Social", "60 MB", R.mipmap.ic_launcher)
        )
        items.add(HomeItem.HorizontalList(horizontalApps))

        items.add(HomeItem.Title("New & Updated"))
        items.add(HomeItem.VerticalApp(AppModel("Zalo", "Message", "4.2 ★", R.mipmap.ic_launcher)))

        val adapter = MainAdapter(items)
        rvMain.adapter = adapter
        rvMain.layoutManager = LinearLayoutManager(this)
    }
}