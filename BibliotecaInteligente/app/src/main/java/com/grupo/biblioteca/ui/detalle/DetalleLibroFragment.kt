package com.grupo.biblioteca.ui.detalle

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.grupo.biblioteca.databinding.FragmentDetalleLibroBinding

class DetalleLibroFragment : Fragment() {

    private var _binding: FragmentDetalleLibroBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: DetalleLibroViewModel
    private lateinit var adapter: ResenaAdapter

    private var imagenSeleccionada: Uri? = null
    private var libroApiId: Int = 0

    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                imagenSeleccionada = it
                binding.ivPreview.setImageURI(it)
                binding.ivPreview.visibility = View.VISIBLE
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalleLibroBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[DetalleLibroViewModel::class.java]

        libroApiId = arguments?.getInt("libroApiId") ?: 0
        val titulo = arguments?.getString("titulo").orEmpty()
        val autor = arguments?.getString("autor").orEmpty()

        binding.tvTitulo.text = titulo
        binding.tvAutor.text = autor

        adapter = ResenaAdapter()

        binding.rvResenas.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@DetalleLibroFragment.adapter
        }

        viewModel.resenas.observe(viewLifecycleOwner) { lista ->
            adapter.submitList(lista)
            binding.tvSinResenas.visibility =
                if (lista.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.promedio.observe(viewLifecycleOwner) { promedio ->
            binding.tvPromedio.text = "%.1f ⭐".format(promedio)
        }

        viewModel.total.observe(viewLifecycleOwner) { total ->
            binding.tvTotal.text = "($total calificaciones)"
        }

        viewModel.mensaje.observe(viewLifecycleOwner) { mensaje ->
            Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()

            // Limpiar formulario
            binding.etComentario.text?.clear()
            binding.ratingInput.rating = 0f
            binding.ivPreview.setImageDrawable(null)
            binding.ivPreview.visibility = View.GONE
            imagenSeleccionada = null
        }

        viewModel.loading.observe(viewLifecycleOwner) { cargando ->
            binding.progressBar.visibility =
                if (cargando) View.VISIBLE else View.GONE
        }

        binding.btnSeleccionarFoto.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnPublicar.setOnClickListener {

            val comentario = binding.etComentario.text?.toString()?.trim().orEmpty()

            viewModel.publicarResena(
                requireContext(),
                libroApiId,
                binding.ratingInput.rating,
                comentario,
                imagenSeleccionada
            )
        }

        viewModel.cargarResenas(libroApiId)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}