package com.example.biblioteca.ui

enum class NavScreens {
    HOME,
    GENEROS,
    LIBRO_DETAIL,
    LIBRO_FORM
}

object NavRoutes {
    const val LIBRO_DETAIL_ROUTE = "LIBRO_DETAIL/{id}"
    const val LIBRO_FORM_ROUTE = "LIBRO_FORM/{id}"

    fun libroDetail(id: Int): String = "${NavScreens.LIBRO_DETAIL.name}/$id"
    fun libroForm(id: Int = 0): String = "${NavScreens.LIBRO_FORM.name}/$id"
}
