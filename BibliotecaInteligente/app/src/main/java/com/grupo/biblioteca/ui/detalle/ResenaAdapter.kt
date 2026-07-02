package com.grupo.biblioteca.ui.detalle

import android.view.*
import androidx.recyclerview.widget.*
import com.grupo.biblioteca.databinding.ItemResenaBinding
import com.grupo.biblioteca.domain.model.Resena
import com.grupo.biblioteca.utils.ImageUtils

class ResenaAdapter : ListAdapter<Resena, ResenaAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemResenaBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(resena: Resena) {
            binding.tvNombre.text = resena.nombreUsuario
            binding.tvFecha.text = resena.fecha
            binding.ratingBar.rating = resena.calificacion
            binding.tvComentario.text = resena.comentario
            binding.tvComentario.visibility = if (resena.comentario.isBlank()) View.GONE else View.VISIBLE

            if (resena.imagenBase64.isNotBlank()) {
                val bitmap = ImageUtils.base64ToBitmap(resena.imagenBase64)
                if (bitmap != null) {
                    binding.ivFoto.setImageBitmap(bitmap)
                    binding.ivFoto.visibility = View.VISIBLE
                } else {
                    binding.ivFoto.visibility = View.GONE
                }
            } else {
                binding.ivFoto.visibility = View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemResenaBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<Resena>() {
        override fun areItemsTheSame(a: Resena, b: Resena) = a.uid == b.uid
        override fun areContentsTheSame(a: Resena, b: Resena) = a == b
    }
}