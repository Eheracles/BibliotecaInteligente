package com.grupo.biblioteca.ui.buscar

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.grupo.biblioteca.R
import com.grupo.biblioteca.data.remote.model.LibroApi
import com.grupo.biblioteca.databinding.FragmentBuscarBinding

class BuscarFragment : Fragment() {

    private var _binding: FragmentBuscarBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: BuscarViewModel
    private lateinit var adapter: BuscarAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBuscarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[BuscarViewModel::class.java]

        adapter = BuscarAdapter(
            onAgregar = { libro -> mostrarDialogoAgregar(libro) },
            onClickItem = { libro -> irADetalle(libro) }
        )
        binding.rvLibros.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLibros.adapter = adapter

        viewModel.libros.observe(viewLifecycleOwner) { adapter.submitList(it) }
        viewModel.loading.observe(viewLifecycleOwner) {
            binding.progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }
        viewModel.mensaje.observe(viewLifecycleOwner) {
            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
        }

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewModel.buscar(query)
                return true
            }
            override fun onQueryTextChange(newText: String?) = false
        })

        binding.fabAgregar.setOnClickListener {
            findNavController().navigate(R.id.agregarLibroApiFragment)
        }

        viewModel.buscar()
    }

    private fun irADetalle(libro: LibroApi) {
        val bundle = Bundle().apply {
            putInt("libroApiId", libro.id)
            putString("titulo", libro.title)
            putString("autor", libro.author)
        }
        findNavController().navigate(R.id.detalleLibroFragment, bundle)
    }

    private fun mostrarDialogoAgregar(libro: LibroApi) {
        val opciones = arrayOf("📚 Por leer", "📖 Leyendo", "✅ Terminado")
        val estados = arrayOf("POR_LEER", "LEYENDO", "TERMINADO")
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Agregar \"${libro.title}\"")
            .setItems(opciones) { _, which ->
                viewModel.agregarABiblioteca(libro, estados[which], uid)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}