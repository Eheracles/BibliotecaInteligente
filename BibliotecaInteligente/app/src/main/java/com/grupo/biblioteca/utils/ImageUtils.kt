package com.grupo.biblioteca.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.ByteArrayOutputStream

object ImageUtils {

    fun uriToBase64Comprimido(context: Context, uri: Uri): String {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()

            // Redimensionar a máximo 400px de ancho
            val ratio = bitmap.width.toFloat() / bitmap.height.toFloat()
            val nuevoAncho = 400
            val nuevoAlto = (nuevoAncho / ratio).toInt()
            val bitmapRedimensionado = Bitmap.createScaledBitmap(bitmap, nuevoAncho, nuevoAlto, true)

            val outputStream = ByteArrayOutputStream()
            bitmapRedimensionado.compress(Bitmap.CompressFormat.JPEG, 50, outputStream)
            val bytes = outputStream.toByteArray()

            android.util.Base64.encodeToString(bytes, android.util.Base64.DEFAULT)
        } catch (e: Exception) {
            ""
        }
    }

    fun base64ToBitmap(base64: String): Bitmap? {
        return try {
            val bytes = android.util.Base64.decode(base64, android.util.Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        } catch (e: Exception) {
            null
        }
    }
}