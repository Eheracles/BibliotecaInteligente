package com.grupo.biblioteca.ui.buscar

import android.view.*
import androidx.recyclerview.widget.*
import com.grupo.biblioteca.data.remote.model.LibroApi
import com.grupo.biblioteca.databinding.ItemLibroBuscarBinding

class BuscarAdapter(
    private val onAgregar: (LibroApi) -> Unit,
    private val onClickItem: (LibroApi) -> Unit
) : ListAdapter<LibroApi, BuscarAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemLibroBuscarBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(libro: LibroApi) {
            binding.tvTitulo.text = libro.title
            binding.tvAutor.text = libro.author
            binding.tvIsbn.text = "ISBN: ${libro.isbn}"
            binding.tvCategoria.text = libro.category?.name ?: "Sin categoría"
            binding.tvStock.text = "Stock: ${libro.stock}"
            binding.btnAgregar.setOnClickListener { onAgregar(libro) }
            binding.root.setOnClickListener { onClickItem(libro) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemLibroBuscarBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<LibroApi>() {
        override fun areItemsTheSame(a: LibroApi, b: LibroApi) = a.id == b.id
        override fun areContentsTheSame(a: LibroApi, b: LibroApi) = a == b
    }
}