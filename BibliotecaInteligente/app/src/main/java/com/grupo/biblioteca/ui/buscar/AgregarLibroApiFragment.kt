package com.grupo.biblioteca.ui.buscar

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.grupo.biblioteca.databinding.FragmentAgregarLibroApiBinding

class AgregarLibroApiFragment : Fragment() {

    private var _binding: FragmentAgregarLibroApiBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: AgregarLibroApiViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAgregarLibroApiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[AgregarLibroApiViewModel::class.java]

        viewModel.mensaje.observe(viewLifecycleOwner) {
            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
        }

        viewModel.exito.observe(viewLifecycleOwner) {
            if (it) requireActivity().onBackPressed()
        }

        viewModel.loading.observe(viewLifecycleOwner) {
            binding.progressBar.visibility = if (it) View.VISIBLE else View.GONE
            binding.btnGuardar.isEnabled = !it
        }

        binding.btnGuardar.setOnClickListener {
            val titulo = binding.etTitulo.text.toString().trim()
            val autor = binding.etAutor.text.toString().trim()
            val isbn = binding.etIsbn.text.toString().trim()

            if (titulo.isEmpty()) { binding.etTitulo.error = "Requerido"; return@setOnClickListener }
            if (autor.isEmpty()) { binding.etAutor.error = "Requerido"; return@setOnClickListener }
            if (isbn.isEmpty()) { binding.etIsbn.error = "Requerido"; return@setOnClickListener }

            viewModel.crearLibro(
                requireContext(),
                titulo, autor, isbn
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}