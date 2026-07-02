package com.grupo.biblioteca.ui.biblioteca

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.tabs.TabLayout
import com.google.firebase.auth.FirebaseAuth
import com.grupo.biblioteca.data.local.entity.LibroEntity
import com.grupo.biblioteca.databinding.FragmentBibliotecaBinding

class BibliotecaFragment : Fragment() {

    private var _binding: FragmentBibliotecaBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: BibliotecaViewModel
    private lateinit var adapter: BibliotecaAdapter
    private val uid get() = FirebaseAuth.getInstance().currentUser?.uid ?: ""
    private val estados = listOf("POR_LEER", "LEYENDO", "TERMINADO")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBibliotecaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[BibliotecaViewModel::class.java]

        adapter = BibliotecaAdapter(
            onCalificar = { mostrarDialogoCalificacion(it) },
            onEliminar = { viewModel.eliminar(it) },
            onCambiarEstado = { mostrarDialogoCambiarEstado(it) }
        )
        binding.rvLibros.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLibros.adapter = adapter

        cargarPorEstado(0)

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) { cargarPorEstado(tab?.position ?: 0) }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun cargarPorEstado(index: Int) {
        viewModel.getLibros(uid, estados[index]).observe(viewLifecycleOwner) {
            adapter.submitList(it)
            binding.tvVacio.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun mostrarDialogoCalificacion(libro: LibroEntity) {
        val input = EditText(requireContext()).apply { hint = "Calificación (1-5)" ; inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL }
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Calificar \"${libro.titulo}\"")
            .setView(input)
            .setPositiveButton("Guardar") { _, _ ->
                val cal = input.text.toString().toFloatOrNull()
                if (cal != null && cal in 1f..5f) viewModel.actualizarCalificacion(libro, cal)
                else Toast.makeText(requireContext(), "Calificación entre 1 y 5", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun mostrarDialogoCambiarEstado(libro: LibroEntity) {
        val opciones = arrayOf("📚 Por leer", "📖 Leyendo", "✅ Terminado")
        val estados = arrayOf("POR_LEER", "LEYENDO", "TERMINADO")
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Cambiar estado")
            .setItems(opciones) { _, which -> viewModel.actualizarEstado(libro, estados[which]) }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
