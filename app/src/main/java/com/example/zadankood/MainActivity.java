package com.example.zadankood;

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

public class MainActivity extends AppCompatActivity {
    private EditText txtLiczby;
    private TextView wynik;
    private TextView blad;
    private Button przyciskSortuj;
    private Button przyciskWyczysc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtLiczby = findViewById(R.id.txtLiczby);
        wynik = findViewById(R.id.Wynik);
        blad = findViewById(R.id.Blad);
        przyciskSortuj = findViewById(R.id.przyciskSortuj);
        przyciskWyczysc = findViewById(R.id.przyciskWyczysc);

        przyciskSortuj.setOnClickListener(v -> {
            blad.setText("");

            String tekst = txtLiczby.getText().toString().trim();

            if(tekst.isEmpty()){
                blad.setText("Pole nie może być puste");
                wynik.setText("Wynik sortowania:");
                return;
            }

            String zamieniony = tekst.replace(",", " ");
            String[] elementy = zamieniony.split(" ");

            if(elementy.length != 10){
                blad.setText("Należy podać dokładnie 10 liczb, a (podano: " + elementy.length + ")");
                wynik.setText("Wynik sortowania:");
                return;
            }

            int[] liczby = new int[10];
            try {
                for(int i = 0; i < 10; i++){
                    liczby[i] = Integer.parseInt(elementy[i]);
                }
            } catch (NumberFormatException e) {
                blad.setText("No i jest źle, wszystkie wprowadzone wartości muszą być liczbami całkowitymi");
                wynik.setText("Wynik sortowania:");
                return;
            }

            for(int i = 0; i < liczby.length - 1; i++){
                for(int j = 0; j < liczby.length - 1 - i; j++){
                    if(liczby[j] < liczby[j + 1]){
                        int temp = liczby[j];
                        liczby[j] = liczby[j + 1];
                        liczby[j + 1] = temp;
                    }
                }
            }

            StringBuilder wynikS = new StringBuilder();
            for(int i = 0; i < liczby.length; i++){
                wynikS.append(liczby[i]);
                if(i < liczby.length - 1){
                    wynikS.append(", ");
                }
            }

            wynik.setText("Wynik sortowania:" + wynikS.toString());
        });

        przyciskWyczysc.setOnClickListener(v -> {
            txtLiczby.setText("");
            wynik.setText("Wynik sortowania:");
            blad.setText("");
        });
    }
}