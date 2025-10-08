package com.example.projektiga;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    public static final String REPLY_MESSAGE = "PESAN";
    private EditText editText;

    private TextView textView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        textView=findViewById(R.id.text_message);
        editText=findViewById(R.id.editText);

        Intent intent = getIntent();
        String massage = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);
        textView.setText(massage);

    }

    public void openFirstActivity(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        String message=editText.getText().toString();
        intent.putExtra(REPLY_MESSAGE , message);
        startActivity(intent);
        finish();
    }
}