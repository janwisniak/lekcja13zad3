package com.example.sharedpreferences.;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "LicznikPrefs";
    private static final String KEY_COUNT = "LiczbaUruchomien";

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);

        // Pobiera dane
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        int liczbaUruchomien = prefs.getInt(KEY_COUNT, 0);

        // Zwiększa o1
        liczbaUruchomien++;

        // Zapisz zaktualizowaną wartość
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt(KEY_COUNT, liczbaUruchomien);
        editor.apply();

        // Wyświetl liczbę uruchomień
        textView.setText("Liczba uruchomień: " + liczbaUruchomien);
    }
}