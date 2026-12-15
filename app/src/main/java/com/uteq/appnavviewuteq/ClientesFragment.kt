package com.uteq.appnavviewuteq

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.uteq.appnavviewuteq.databinding.FragmentClientesBinding

class ClientesFragment : Fragment() {

    private var _binding: FragmentClientesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentClientesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnVerDetalle1.setOnClickListener {
            navegarADetalle(
                getString(R.string.client1_name),
                getString(R.string.client1_detail)
            )
        }
        binding.btnVerDetalle2.setOnClickListener {
            navegarADetalle(
                getString(R.string.client2_name),
                getString(R.string.client2_detail)
            )
        }
        binding.btnVerDetalle3.setOnClickListener {
            navegarADetalle(
                getString(R.string.client3_name),
                getString(R.string.client3_detail)
            )
        }
    }

    private fun navegarADetalle(nombre: String, detalle: String) {
        val bundle = Bundle().apply {
            putString("cliente_nombre", nombre)
            putString("cliente_detalle", detalle)
        }
        findNavController().navigate(R.id.action_clientes_to_detalle, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
