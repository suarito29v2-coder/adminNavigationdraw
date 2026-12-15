package com.example.adminnavigationdraw

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.button.MaterialButton

class ClientesFragment : Fragment(R.layout.fragment_clientes) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val boton = view.findViewById<MaterialButton>(R.id.btn_detalle)

        boton.setOnClickListener {
            findNavController().navigate(R.id.action_clientes_to_detalle)
        }
    }
}