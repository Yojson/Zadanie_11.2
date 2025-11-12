package com.example.zadanie_112;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button button;
    private EditText number1;
    private EditText number2;

    public static final String EXTRA_RESULT = "com.example.zadanie_112.RESULT";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handle_button_click();
            }
        });
    }

    private void handle_button_click() {

        String text1 = number1.getText().toString().trim();
        String text2 = number2.getText().toString().trim();

        if (text1.isEmpty() || text2.isEmpty()) {
            number1.setError("Wpisz liczbę");
            number2.setError("Wpisz liczbę");
            return;
        }

        double num1 = Double.parseDouble(text1);
        double num2 = Double.parseDouble(text2);
        double result = num1 + num2;

        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra(EXTRA_RESULT, result);
        startActivity(intent);


    }
}
