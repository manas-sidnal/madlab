package com.example.labexam;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView ctr;
    Button start, stop;
    int counter = 0;
    boolean running = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        start = findViewById(R.id.btn_start);
        stop = findViewById(R.id.btn_stop);
        ctr = findViewById(R.id.counter);

        start.setOnClickListener(v -> {
            counter = 0;
            running = true;
            new MyCounter().start();
        });

        stop.setOnClickListener(v -> running = false);
    }

    Handler handler = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(Message m) {
            ctr.setText(String.valueOf(m.what));
        }
    };

    class MyCounter extends Thread {
        @Override
        public void run() {
            while (running) {
                counter++;
                handler.sendEmptyMessage(counter);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
