package com.grupo.biblioteca.ui.biblioteca

import android.view.*
import androidx.recyclerview.widget.*
import com.grupo.biblioteca.data.local.entity.LibroEntity
import com.grupo.biblioteca.databinding.ItemLibroBibliotecaBinding

class BibliotecaAdapter(
    private val onCalificar: (LibroEntity) -> Unit,
    private val onEliminar: (LibroEntity) -> Unit,
    private val onCambiarEstado: (LibroEntity) -> Unit
) : ListAdapter<LibroEntity, BibliotecaAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemLibroBibliotecaBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(libro: LibroEntity) {
            binding.tvTitulo.text = libro.titulo
            binding.tvAutor.text = libro.autor
            binding.tvCategoria.text = libro.categoria.ifEmpty { "Sin categoría" }
            binding.tvCalificacion.text = if (libro.calificacion > 0) "⭐ %.1f".format(libro.calificacion) else "Sin calificación"
            if (libro.totalPaginas > 0) {
                binding.tvPaginas.text = "${libro.paginasLeidas}/${libro.totalPaginas} páginas"
                binding.progressPaginas.max = libro.totalPaginas
                binding.progressPaginas.progress = libro.paginasLeidas
                binding.progressPaginas.visibility = View.VISIBLE
            } else {
                binding.tvPaginas.text = ""
                binding.progressPaginas.visibility = View.GONE
            }
            binding.btnCalificar.setOnClickListener { onCalificar(libro) }
            binding.btnEliminar.setOnClickListener { onEliminar(libro) }
            binding.btnCambiarEstado.setOnClickListener { onCambiarEstado(libro) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemLibroBibliotecaBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<LibroEntity>() {
        override fun areItemsTheSame(a: LibroEntity, b: LibroEntity) = a.id == b.id
        override fun areContentsTheSame(a: LibroEntity, b: LibroEntity) = a == b
    }
}
