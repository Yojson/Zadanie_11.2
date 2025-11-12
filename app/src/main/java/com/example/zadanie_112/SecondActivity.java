package com.example.zadanie_112;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        textView = findViewById(R.id.textView);


        double result = getIntent().getDoubleExtra(MainActivity.EXTRA_RESULT, 0);

        textView.setText("Wynik dodawania: " + result);
    }
}
