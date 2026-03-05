package com.example.sliderssteven;



import android.graphics.Color;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private View viewCanvas;
    private SeekBar seekRojo, seekVerde, seekAzul;
    private TextView txtRojo, txtVerde, txtAzul, txtHex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // enlazamos el xml con nuestro codigo java el main
        viewCanvas = findViewById(R.id.viewCanvas);
        seekRojo = findViewById(R.id.seekRojo);
        seekVerde = findViewById(R.id.seekVerde);
        seekAzul = findViewById(R.id.seekAzul);

        txtRojo = findViewById(R.id.txtRojo);
        txtVerde = findViewById(R.id.txtVerde);
        txtAzul = findViewById(R.id.txtAzul);
        txtHex = findViewById(R.id.txtHex);

        // aqui los listener para los 3 slders las barritas q se ajustan
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                actualizarColor(); // esto lo cmbia en tiempo real
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        };

        seekRojo.setOnSeekBarChangeListener(listener);
        seekVerde.setOnSeekBarChangeListener(listener);
        seekAzul.setOnSeekBarChangeListener(listener);

        // aqui pintaremos el color inicial
        actualizarColor();
    }

    private void actualizarColor() {
        int r = seekRojo.getProgress();
        int g = seekVerde.getProgress();
        int b = seekAzul.getProgress();

        // aqui es dnd ctualizaremos el texto
        txtRojo.setText("Rojo: " + r);
        txtVerde.setText("Verde: " + g);
        txtAzul.setText("Azul: " + b);

        // cambiar color del cava
        int color = Color.rgb(r, g, b);
        viewCanvas.setBackgroundColor(color);

        // con esto formula pasamos a hexadecimal
        String hex = String.format("#%02X%02X%02X", r, g, b);
        txtHex.setText("Color: " + hex);
    }
}
