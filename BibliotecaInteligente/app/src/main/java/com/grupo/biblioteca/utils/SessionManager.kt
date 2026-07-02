package com.grupo.biblioteca.utils

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences("biblioteca_prefs", Context.MODE_PRIVATE)

    fun guardarToken(token: String) {
        prefs.edit().putString("api_token", token).apply()
    }

    fun getToken(): String? = prefs.getString("api_token", null)

    fun getAuthHeader(): String = "Bearer ${getToken()}"

    fun cerrarSesion() {
        prefs.edit().remove("api_token").apply()
    }

    fun estaLogueado(): Boolean = getToken() != null
}