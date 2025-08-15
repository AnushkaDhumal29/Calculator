package com.v2v.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText num1ET, num2ET;
    Button add, sub, mul, div;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        num1ET = findViewById(R.id.num1);
        num2ET = findViewById(R.id.num2);
        add = findViewById(R.id.btn1);
        sub = findViewById(R.id.btn2);
        mul = findViewById(R.id.btn3);
        div = findViewById(R.id.btn4);
        resultText = findViewById(R.id.resultText);

        // Lambda click listeners
        add.setOnClickListener(v -> performOperation('+'));
        sub.setOnClickListener(v -> performOperation('-'));
        mul.setOnClickListener(v -> performOperation('*'));
        div.setOnClickListener(v -> performOperation('/'));
    }


    private void performOperation(char operator) {
        String s1 = num1ET.getText().toString();
        String s2 = num2ET.getText().toString();


        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }


        double n1 = Double.parseDouble(s1);
        double n2 = Double.parseDouble(s2);
        double result = 0;

        if (operator == '/' && n2 == 0) {
            Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
            return;
        }

        if (operator == '+') result = n1 + n2;
        else if (operator == '-') result = n1 - n2;
        else if (operator == '*') result = n1 * n2;
        else if (operator == '/') result = n1 / n2;
        resultText.setText("Result: " + result);

        if (result % 1 == 0) {
            resultText.setText("Result: " + (int) result);
        } else {

            resultText.setText("Result: " + result);
        }

    }
}
