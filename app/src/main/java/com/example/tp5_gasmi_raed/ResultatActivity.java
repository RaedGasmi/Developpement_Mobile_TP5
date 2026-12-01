package com.example.tp5_gasmi_raed;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultatActivity extends AppCompatActivity {
    TextView txtResultat, txtEtat;
    Button btnCall, btnBack;

    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultat);

        txtResultat = findViewById(R.id.txtIMC);
        txtEtat = findViewById(R.id.txtEtat);
        btnCall = findViewById(R.id.btnCall);
        btnBack = findViewById(R.id.btnBack);

        String prenom = getIntent().getStringExtra("Prenom");
        double imc = getIntent().getDoubleExtra("IMC", 0);
        String sexe = getIntent().getStringExtra("Sexe");

        String civilite = "Femme".equals(sexe) ? "Madame" : "Monsieur";
        txtResultat.setText(civilite + " " + prenom + ", votre IMC est : " + String.format("%.2f", imc));

        if(imc<18.5) txtEtat.setText("maigre");
        else if (imc<25) txtEtat.setText("normal");
        else if (imc<30) txtEtat.setText("surpoids");
        else txtEtat.setText("obésité");

        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent call = new Intent(Intent.ACTION_DIAL);
                call.setData(Uri.parse("tel:123"));
                startActivity(call);
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }
}