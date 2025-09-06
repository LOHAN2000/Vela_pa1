package com.aevy.vela_pa1.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.aevy.vela_pa1.R;

import java.util.Random;


public class Aleatorio extends Fragment {

    private Button btnGenerar;
    private TextView tvNumero, tvValidacion;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view  = inflater.inflate(R.layout.fragment_aleatorio, container, false);

        btnGenerar = view.findViewById(R.id.btnGenerarNumero);
        tvNumero = view.findViewById(R.id.tvNumeroGenerado);
        tvValidacion = view.findViewById(R.id.tvValidacion);

        btnGenerar.setOnClickListener(T -> generarNumero());

        return view;
    }

    private void generarNumero() {
        Random rand = new Random();
        int numero = rand.nextInt(5000) + 100000;
        tvNumero.setText("Número" + numero);

        int impares = 0;
        int temp = numero;
        while (temp > 0) {
            int digito = temp % 10;
            if (digito % 2 != 0) impares++;
            temp /= 10;
        }

        if (impares >= 3) {
            tvValidacion.setText("El numero posee 3 numeros impares, es apto para el experimento");
        } else {
            tvValidacion.setText("El numero no es apto para el experimento debido a que no cuenta con el numero necesario de impares");
        }

    }
}