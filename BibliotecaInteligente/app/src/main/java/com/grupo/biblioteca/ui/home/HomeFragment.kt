package com.grupo.biblioteca.ui.home

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.github.mikephil.charting.data.*
import com.google.firebase.auth.FirebaseAuth
import com.grupo.biblioteca.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: HomeViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val email = FirebaseAuth.getInstance().currentUser?.email ?: ""
        binding.tvBienvenida.text = "Hola, ${email.substringBefore("@")} 👋"

        viewModel.contarPorLeer(uid).observe(viewLifecycleOwner) { binding.tvPorLeer.text = it.toString() }
        viewModel.contarLeyendo(uid).observe(viewLifecycleOwner) { binding.tvLeyendo.text = it.toString() }
        viewModel.contarTerminados(uid).observe(viewLifecycleOwner) { binding.tvTerminados.text = it.toString() }
        viewModel.promedio(uid).observe(viewLifecycleOwner) {
            binding.tvPromedio.text = "%.1f ⭐".format(it ?: 0f)
        }

        viewModel.estadisticas(uid).observe(viewLifecycleOwner) { libros ->
            val entries = listOf(
                BarEntry(0f, libros[0].toFloat()),
                BarEntry(1f, libros[1].toFloat()),
                BarEntry(2f, libros[2].toFloat())
            )
            val dataSet = BarDataSet(entries, "Libros").apply {
                colors = listOf(
                    android.graphics.Color.parseColor("#6200EE"),
                    android.graphics.Color.parseColor("#03DAC5"),
                    android.graphics.Color.parseColor("#FF6384")
                )
            }
            binding.barChart.apply {
                data = BarData(dataSet)
                xAxis.valueFormatter = com.github.mikephil.charting.formatter.IndexAxisValueFormatter(
                    listOf("Por leer", "Leyendo", "Terminados")
                )
                description.isEnabled = false
                animateY(800)
                invalidate()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
