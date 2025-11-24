package vn.edu.hust.playstore

data class AppModel(
    val name: String,
    val category: String,
    val rating: String,
    val imageRes: Int
)

sealed class HomeItem {
    data class Title(val title: String) : HomeItem()

    data class VerticalApp(val app: AppModel) : HomeItem()

    data class HorizontalList(val apps: List<AppModel>) : HomeItem()
}