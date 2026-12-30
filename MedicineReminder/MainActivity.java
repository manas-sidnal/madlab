package com.example.labexam;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText medname, meddate;
    Button insert, fetch;
    Spinner day;
    Switch switch1;
    TextView medtxt;
    DatabaseConnection dbconnection;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        medname = findViewById(R.id.medicinename);
        meddate = findViewById(R.id.date);
        insert = findViewById(R.id.insert);
        fetch = findViewById(R.id.fetch);
        day = findViewById(R.id.spinner);
        switch1 = findViewById(R.id.switch1);
        medtxt = findViewById(R.id.medtext);
        dbconnection = new DatabaseConnection(this);

        fetch.setVisibility(View.INVISIBLE);

        // Toggle between Insert mode and Fetch mode
        switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!isChecked) {
                fetch.setVisibility(View.INVISIBLE);
                insert.setVisibility(View.VISIBLE);
                medname.setVisibility(View.VISIBLE);
                medtxt.setVisibility(View.VISIBLE);
            } else {
                fetch.setVisibility(View.VISIBLE);
                insert.setVisibility(View.INVISIBLE);
                medname.setVisibility(View.INVISIBLE);
                medtxt.setVisibility(View.INVISIBLE);
            }
        });

        // Insert medicine into SQLite
        insert.setOnClickListener(v -> {
            String name = medname.getText().toString();
            String date = meddate.getText().toString();
            String time = day.getSelectedItem().toString();

            if (dbconnection.insertvalues(name, date, time)) {
                Toast.makeText(this, "Data Inserted", Toast.LENGTH_LONG).show();
                medname.setText("");
                meddate.setText("");
            } else {
                Toast.makeText(this, "Data Not Inserted", Toast.LENGTH_LONG).show();
            }
        });

        // Fetch medicines for selected date and time
        fetch.setOnClickListener(v -> {
            String date = meddate.getText().toString();
            String time = day.getSelectedItem().toString();
            StringBuilder med = new StringBuilder();

            Cursor c = dbconnection.FetchData(date, time);
            if (c.moveToFirst()) {
                do {
                    med.append(c.getString(c.getColumnIndexOrThrow("MedicineName"))).append("\n");
                } while (c.moveToNext());
                Toast.makeText(this, med.toString(), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "No Entries in Database", Toast.LENGTH_SHORT).show();
            }
            c.close();
        });
    }
}
