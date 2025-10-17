package com.ejemplo.costedeviaje;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import com.ejemplo.costedeviaje.databinding.ActivityMainBinding;
import java.text.DecimalFormat;

/**
 * CosteDeViaje - App creada por Alejandro Ramon Rolon Vazquez
 * Grupo: Viajeros-X (nombre que refleja la app)
 *
 * Esta Activity implementa Data Binding para conectar layout con la lógica Java.
 * Calcula el coste total de un viaje en función de:
 *  - distancia (km)
 *  - consumo medio (L/100km)
 *  - precio de combustible (€/L)
 *
 * Se incluyen validaciones simples y formato del resultado.
 */
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private final DecimalFormat df = new DecimalFormat("#0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Inflamos el layout usando Data Binding
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        binding.setActivity(this);

        binding.btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularCoste();
            }
        });
    }

    // Método llamado desde el botón para realizar el cálculo
    public void calcularCoste() {
        String distanciaStr = binding.inputDistancia.getText().toString().trim();
        String consumoStr = binding.inputConsumo.getText().toString().trim();
        String precioStr = binding.inputPrecio.getText().toString().trim();

        if (distanciaStr.isEmpty() || consumoStr.isEmpty() || precioStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.msg_campos_vacios), Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double distancia = Double.parseDouble(distanciaStr);
            double consumo = Double.parseDouble(consumoStr);
            double precio = Double.parseDouble(precioStr);

            // Fórmula: litros = (distancia * consumo) / 100
            double litros = (distancia * consumo) / 100.0;
            double coste = litros * precio;

            String resultado = getString(R.string.resultado_formato,
                df.format(litros), df.format(coste));

            binding.tvResultado.setText(resultado);
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.msg_error_numero), Toast.LENGTH_SHORT).show();
        }
    }
}
