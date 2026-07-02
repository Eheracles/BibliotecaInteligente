package com.grupo.biblioteca.ui.buscar

import android.content.Context
import androidx.lifecycle.*
import com.grupo.biblioteca.data.remote.RetrofitClient
import com.grupo.biblioteca.data.remote.model.CrearLibroRequest
import com.grupo.biblioteca.data.remote.model.LoginRequest
import com.grupo.biblioteca.utils.SessionManager
import kotlinx.coroutines.launch

class AgregarLibroApiViewModel : ViewModel() {

    private val _mensaje = MutableLiveData<String>()
    val mensaje: LiveData<String> = _mensaje

    private val _exito = MutableLiveData<Boolean>()
    val exito: LiveData<Boolean> = _exito

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun crearLibro(context: Context, titulo: String, autor: String, isbn: String) {
        viewModelScope.launch {
            _loading.value = true
            try {
                val session = SessionManager(context)

                // Si no hay token, hace login automático
                if (!session.estaLogueado()) {
                    val loginResp = RetrofitClient.instance.loginApi(
                        LoginRequest("eduardoheracles@gmail.com", "12345678")
                    )
                    if (loginResp.isSuccessful) {
                        session.guardarToken(loginResp.body()!!.access_token)
                    } else {
                        _mensaje.value = "Error al autenticar con la API"
                        _loading.value = false
                        return@launch
                    }
                }

                val response = RetrofitClient.instance.crearLibro(
                    token = session.getAuthHeader(),
                    libro = CrearLibroRequest(titulo, autor, isbn, 1, 1)
                )

                if (response.isSuccessful) {
                    _mensaje.value = "Libro agregado a la API correctamente"
                    _exito.value = true
                } else if (response.code() == 401) {
                    // Token expirado, hace login de nuevo
                    session.cerrarSesion()
                    _mensaje.value = "Sesión expirada, intenta de nuevo"
                } else {
                    _mensaje.value = "Error: ${response.code()}"
                }
            } catch (e: Exception) {
                _mensaje.value = "Sin conexión: ${e.message}"
            } finally {
                _loading.value = false
            }
        }
    }
}