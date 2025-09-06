package com.aevy.vela_pa1.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.aevy.vela_pa1.R;


public class Area extends Fragment {

    private EditText etLadoA, etLadoB, etLadoC;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_area, container, false);
        etLadoA = view.findViewById(R.id.etLadoA);
        etLadoB = view.findViewById(R.id.etLadoB);
        etLadoC = view.findViewById(R.id.etLadoC);
        btnCalcular = view.findViewById(R.id.btnCalcularArea);
        tvResultado = view.findViewById(R.id.tvResultadoArea);

        btnCalcular.setOnClickListener(v -> calcularArea());

        return view;
    }

    private void calcularArea() {
        Double a = toDouble(etLadoA);
        Double b = toDouble(etLadoB);
        Double c = toDouble(etLadoC);

        if (a == null || b == null || c == null) {
            Toast.makeText(getContext(), "Ingrese los tres lados", Toast.LENGTH_SHORT).show();
            return;
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            Toast.makeText(getContext(), "Los lados no forman un triángulo válido", Toast.LENGTH_SHORT).show();
            tvResultado.setText("Área: -");
            return;
        }

        // Fórmula de Herón
        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        tvResultado.setText("Área: " + area);
    }

    private Double toDouble(EditText et) {
        String s = et.getText() == null ? "" : et.getText().toString().trim().replace(",", ".");
        if (s.isEmpty()) return null;
        try { return Double.parseDouble(s); } catch (Exception e) { return null; }
    }
}