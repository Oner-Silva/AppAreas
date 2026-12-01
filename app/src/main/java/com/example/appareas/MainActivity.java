package com.example.appareas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appareas.modelo.Circulo;
import com.example.appareas.modelo.Cuadrado;
import com.example.appareas.modelo.FiguraG;
import com.example.appareas.modelo.Rectangulo;
import com.example.appareas.modelo.Triangulo;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgFiguras;
    private RadioButton rbCuadrado, rbRectangulo, rbTriangulo, rbCirculo;
    private EditText etAncho, etAlto;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left + 48, systemBars.top + 48, systemBars.right + 48, systemBars.bottom + 48);
            return insets;
        });

        rgFiguras = findViewById(R.id.rgFiguras);
        rbCuadrado = findViewById(R.id.rbCuadrado);
        rbRectangulo = findViewById(R.id.rbRectangulo);
        rbTriangulo = findViewById(R.id.rbTriangulo);
        rbCirculo = findViewById(R.id.rbCirculo);
        etAncho = findViewById(R.id.etAncho);
        etAlto = findViewById(R.id.etAlto);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularAreaFigura();
            }
        });
    }

    private void calcularAreaFigura() {
        int idSeleccionado = rgFiguras.getCheckedRadioButtonId();
        if (idSeleccionado == -1) {
            Toast.makeText(this, "Seleccione una figura geométrica", Toast.LENGTH_SHORT).show();
            return;
        }

        String strAncho = etAncho.getText().toString().trim();
        String strAlto = etAlto.getText().toString().trim();

        if (strAncho.isEmpty() || strAlto.isEmpty()) {
            Toast.makeText(this, "Ingrese ambos valores (Ancho y Alto)", Toast.LENGTH_SHORT).show();
            return;
        }

        double ancho = Double.parseDouble(strAncho);
        double alto = Double.parseDouble(strAlto);

        if (ancho <= 0 || alto <= 0) {
            Toast.makeText(this, "Los valores deben ser mayores a cero", Toast.LENGTH_SHORT).show();
            return;
        }

        FiguraG figura = null;

        if (idSeleccionado == R.id.rbCuadrado) {
            figura = new Cuadrado(ancho, alto);
        } else if (idSeleccionado == R.id.rbRectangulo) {
            figura = new Rectangulo(ancho, alto);
        } else if (idSeleccionado == R.id.rbTriangulo) {
            figura = new Triangulo(ancho, alto);
        } else if (idSeleccionado == R.id.rbCirculo) {
            figura = new Circulo(ancho, alto);
        }

        if (figura != null) {
            double area = figura.calcularArea();
            if (area == -1) {
                tvResultado.setText("• Area: Error (Ancho y Alto deben ser iguales)");
            } else {
                tvResultado.setText(String.format("• Area: %.2f", area));
            }
        }
    }
}