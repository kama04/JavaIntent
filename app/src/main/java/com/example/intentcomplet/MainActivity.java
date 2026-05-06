package com.example.intentcomplet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editText1;
    private Button btn1;
    public static final int ID_ACTIVITY2 = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn1 = findViewById(R.id.btn1);
        editText1 = findViewById(R.id.editText1);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String envoyerData = editText1.getText().toString().trim();
                if (envoyerData.equals("")) return;

                Intent monIntent = new Intent(getApplicationContext(), Activity2.class);
                monIntent.putExtra("dataSend", envoyerData);
                startActivityForResult(monIntent, ID_ACTIVITY2);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ID_ACTIVITY2) {
            if (resultCode == RESULT_OK) {
                String retour = data.getStringExtra("dataRetour");
                editText1.setText(retour);
            }
        }
    }
}