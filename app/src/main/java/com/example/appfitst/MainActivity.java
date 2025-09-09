package com.example.appfitst;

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

    EditText editText;

    double firstValue = 0;
    String operator = "";
    boolean isNewOp = true;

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
        editText = findViewById(R.id.editText);
    }

    // Кнопки цифр і "."
    public void clickNumber(View view) {
        if (isNewOp) {
            editText.setText("");
            isNewOp = false;
        }

        if (view instanceof Button) {
            Button b = (Button) view;
            String number = editText.getText().toString();
            number += b.getText().toString();
            editText.setText(number);
        }
    }

    // Оператори (+, -, *, /, %)
    public void clickOperator(View view) {
        if (view instanceof Button) {
            Button b = (Button) view;
            operator = b.getText().toString();
            firstValue = Double.parseDouble(editText.getText().toString());
            isNewOp = true;
        }
    }

    // "="
    public void clickEqual(View view) {
        double secondValue = Double.parseDouble(editText.getText().toString());
        double result = 0;

        switch (operator) {
            case "+": result = firstValue + secondValue; break;
            case "-": result = firstValue - secondValue; break;
            case "*": result = firstValue * secondValue; break;
            case "/":
                if (secondValue != 0) {
                    result = firstValue / secondValue;
                } else {
                    editText.setText("Error");
                    return;
                }
                break;
            case "%": result = firstValue % secondValue; break;
        }

        editText.setText(result + "");
        isNewOp = true;
    }

    // AC
    public void clickAC(View view) {
        editText.setText("0");
        firstValue = 0;
        operator = "";
        isNewOp = true;
    }

    // +/-
    public void clickPlusMinus(View view) {
        String text = editText.getText().toString();
        if (text.startsWith("-")) {
            editText.setText(text.substring(1));
        } else {
            editText.setText("-" + text);
        }
    }
}
