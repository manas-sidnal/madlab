package com.example.labexam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, bdot, bcl, bplus, bminus, bmulti, bdiv, beql;
    EditText ET_Result;
    float v1, v2;
    boolean add = false, sub = false, multi = false, div = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ET_Result = findViewById(R.id.ET_Result);
        b1 = findViewById(R.id.btn_one);
        b2 = findViewById(R.id.btn_two);
        b3 = findViewById(R.id.btn_three);
        b4 = findViewById(R.id.btn_four);
        b5 = findViewById(R.id.btn_five);
        b6 = findViewById(R.id.btn_six);
        b7 = findViewById(R.id.btn_seven);
        b8 = findViewById(R.id.btn_eight);
        b9 = findViewById(R.id.btn_nine);
        b0 = findViewById(R.id.btn_zero);
        bdot = findViewById(R.id.btn_dot);
        bcl = findViewById(R.id.btn_clear);
        bplus = findViewById(R.id.btn_plus);
        bminus = findViewById(R.id.btn_minus);
        bmulti = findViewById(R.id.btn_multi);
        bdiv = findViewById(R.id.btn_divide);
        beql = findViewById(R.id.btn_eql);

        // Digit and dot buttons
        b1.setOnClickListener(v -> ET_Result.append("1"));
        b2.setOnClickListener(v -> ET_Result.append("2"));
        b3.setOnClickListener(v -> ET_Result.append("3"));
        b4.setOnClickListener(v -> ET_Result.append("4"));
        b5.setOnClickListener(v -> ET_Result.append("5"));
        b6.setOnClickListener(v -> ET_Result.append("6"));
        b7.setOnClickListener(v -> ET_Result.append("7"));
        b8.setOnClickListener(v -> ET_Result.append("8"));
        b9.setOnClickListener(v -> ET_Result.append("9"));
        b0.setOnClickListener(v -> ET_Result.append("0"));
        bdot.setOnClickListener(v -> {
            String current = ET_Result.getText().toString();
            if (!current.contains(".")) {
                ET_Result.setText(current.isEmpty() ? "0." : current + ".");
            }
        });

        // Clear button
        bcl.setOnClickListener(v -> ET_Result.setText(""));

        // Operator buttons
        bplus.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            add = true;
            ET_Result.setText("");
        });
        bminus.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            sub = true;
            ET_Result.setText("");
        });
        bmulti.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            multi = true;
            ET_Result.setText("");
        });
        bdiv.setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            div = true;
            ET_Result.setText("");
        });

        // Equals button
        beql.setOnClickListener(v -> {
            v2 = Float.parseFloat(ET_Result.getText().toString());
            if (add) {
                ET_Result.setText(String.valueOf(v1 + v2));
                add = false;
            } else if (sub) {
                ET_Result.setText(String.valueOf(v1 - v2));
                sub = false;
            } else if (multi) {
                ET_Result.setText(String.valueOf(v1 * v2));
                multi = false;
            } else if (div) {
                ET_Result.setText(String.valueOf(v1 / v2));
                div = false;
            }
        });
    }
}
