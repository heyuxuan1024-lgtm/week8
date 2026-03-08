package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);

        findViewById(R.id.buttonPlus).setOnClickListener(v -> performCalculation('+'));
        findViewById(R.id.buttonMinus).setOnClickListener(v -> performCalculation('-'));
        findViewById(R.id.buttonMultiply).setOnClickListener(v -> performCalculation('*'));
        findViewById(R.id.buttonDivide).setOnClickListener(v -> performCalculation('/'));
    }

    private void performCalculation(char operator) {
        String s1 = inputFirstNumber.getText().toString();
        String s2 = inputSecondNumber.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            textResult.setText("Please enter numbers");
            return;
        }

        double n1 = Double.parseDouble(s1);
        double n2 = Double.parseDouble(s2);
        double result = 0;

        // 根据操作符进行运算
        switch (operator) {
            case '+': result = n1 + n2; break;
            case '-': result = n1 - n2; break;
            case '*': result = n1 * n2; break;
            case '/':
                if (n2 != 0) {
                    result = n1 / n2;
                } else {
                    textResult.setText("Error: Div by 0");
                    return;
                }
                break;
        }

        textResult.setText(String.valueOf(result));
    }
}