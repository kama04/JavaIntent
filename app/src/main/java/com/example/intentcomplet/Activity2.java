package com.example.intentcomplet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity2 extends AppCompatActivity {

    private TextView textView2;
    private EditText editTextRetour;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        textView2 = findViewById(R.id.textView2);
        editTextRetour = findViewById(R.id.editTextRetour);
        btnRetour = findViewById(R.id.btnRetour);

        String recupDataSend = getIntent().getStringExtra("dataSend");
        textView2.setText(recupDataSend);

        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String retour = editTextRetour.getText().toString();

                Intent intentRetour = new Intent();
                intentRetour.putExtra("dataRetour", retour);
                setResult(RESULT_OK, intentRetour);
                finish();
            }
        });
    }
}