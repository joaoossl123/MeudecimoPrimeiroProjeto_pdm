package com.example.meudecimoprimeiro_software

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.meudecimoprimeiro_software.databinding.FragmentVisualizacaoBinding

class VisualizacaoFragment : Fragment() {
    private lateinit var binding: FragmentVisualizacaoBinding
    private val viewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentVisualizacaoBinding.inflate(inflater, container, false)
        viewModel.nome.observe(viewLifecycleOwner) { binding.txtNome.text = it }
        viewModel.email.observe(viewLifecycleOwner) { binding.txtEmail.text = it }
        viewModel.telefone.observe(viewLifecycleOwner) { binding.txtTelefone.text = it }
        return binding.root
    }
}
