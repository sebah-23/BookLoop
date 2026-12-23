package com.example.bookloop;

class Category(
    var title: String,
    var category: String,
    var condition: String,
    var description: String,
    var image: Int
) {
    companion object {

        // Datasource
        val items = listOf(
            Category("Clean Code", "Computer Science", "New",
                "A guide to writing readable code.", R.drawable.ic_launcher_foreground),
            Category("The Lean Startup", "Business", "Used",
                "How to build a business by testing ideas.", R.drawable.ic_launcher_foreground),
            Category("Sapiens", "History", "Used",
                "A short history of humankind.", R.drawable.ic_launcher_foreground)
        )

        val books = mutableListOf<String>()
    }

    override fun toString(): String {
        return title
    }


}
