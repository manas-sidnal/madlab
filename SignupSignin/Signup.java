package com.example.labexam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.regex.Pattern;

public class Signup extends AppCompatActivity {
    EditText username, pwd;
    Button signup;

    Pattern lowercase = Pattern.compile("^.*[a-z].*$");
    Pattern uppercase = Pattern.compile("^.*[A-Z].*$");
    Pattern number = Pattern.compile("^.*[0-9].*$");
    Pattern special = Pattern.compile("^.*[@#$%^&*(){},.;/].*$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        pwd = findViewById(R.id.password);
        signup = findViewById(R.id.signup);

        signup.setOnClickListener(v -> {
            String email = username.getText().toString();
            String userpwd = pwd.getText().toString();

            if (email.isEmpty()) {
                Toast.makeText(this, "Username cannot be empty", Toast.LENGTH_LONG).show();
                return;
            }
            if (!isValidPassword(userpwd)) {
                Toast.makeText(this, "Invalid Password", Toast.LENGTH_LONG).show();
                return;
            }

            Intent intent = new Intent(this, Signin.class);
            intent.putExtra("email", email);
            intent.putExtra("userpwd", userpwd);
            startActivity(intent);
        });
    }

    private boolean isValidPassword(String userpwd) {
        if (userpwd.length() < 8) return false;
        if (!lowercase.matcher(userpwd).matches()) return false;
        if (!uppercase.matcher(userpwd).matches()) return false;
        if (!number.matcher(userpwd).matches()) return false;
        if (!special.matcher(userpwd).matches()) return false;
        return true;
    }
}
