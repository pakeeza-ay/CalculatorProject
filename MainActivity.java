package com.example.calculator;


import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    public TextView tf1,tf2;
    CalcValid validator;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        // Hook up displays
        tf1 = findViewById(R.id.tf1);
        tf2 = findViewById(R.id.tf2);

        // Create validator
        validator = new CalcValid(this);

        // Hook up all buttons — same as addActionListener in Swing
        int[] buttonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                R.id.btn8, R.id.btn9, R.id.btnAdd, R.id.btnSub,
                R.id.btnMul, R.id.btnDiv, R.id.btnEq, R.id.btnDot,
                R.id.btnC, R.id.btnDel, R.id.btnPi, R.id.btnE
        };

        for (int id : buttonIds) {
            findViewById(id).setOnClickListener(validator);
        }
    }
}