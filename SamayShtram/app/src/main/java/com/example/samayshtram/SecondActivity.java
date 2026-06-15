package com.example.samayshtram;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class SecondActivity extends AppCompatActivity {
    TextView t1, t2, t3, t4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        t1 = findViewById(R.id.name);
        t2 = findViewById(R.id.act);
        t3 = findViewById(R.id.date);
        t4 = findViewById(R.id.time);

        String str1 = getIntent().getStringExtra("msg1");
        String str2 = getIntent().getStringExtra("msg2");
        String str3 = getIntent().getStringExtra("msg4");
        String str4 = getIntent().getStringExtra("msg3");

        t1.setText("Name: " + str1);
        t2.setText("Activity: " + str2);
        t3.setText("Date: " + str3);
        t4.setText("Time: " + str4);
    }
}