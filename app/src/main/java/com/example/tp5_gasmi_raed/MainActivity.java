package com.example.tp5_gasmi_raed;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText editPrenom, editPoids, editTaille;
    private RadioButton rbHomme, rbFemme;
    private Button btnCalculer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        editPrenom = findViewById(R.id.editPrenom);
        editPoids = findViewById(R.id.editPoids);
        editTaille = findViewById(R.id.editTaille);
        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);
        btnCalculer = findViewById(R.id.btnCalculer);

        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String prenom = editPrenom.getText().toString().trim();
                String sPoids = editPoids.getText().toString().trim();
                String sTaille = editTaille.getText().toString().trim();

                if (prenom.isEmpty() || sPoids.isEmpty() || sTaille.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Remplissez tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }

                float poids = Float.parseFloat(sPoids);
                float taille = Float.parseFloat(sTaille);
                if (taille <= 0) {
                    Toast.makeText(MainActivity.this, "Taille invalide", Toast.LENGTH_SHORT).show();
                    return;
                }

                double imc = poids / (taille * taille);
                String sexe = rbHomme.isChecked() ? "Homme" : "Femme";

                Intent i = new Intent(MainActivity.this, ResultatActivity.class);
                i.putExtra("Prenom", prenom);
                i.putExtra("IMC", imc);
                i.putExtra("Sexe", sexe);
                startActivity(i);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}