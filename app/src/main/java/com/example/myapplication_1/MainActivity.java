package com.example.myapplication_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView tvWelcome;
    private EditText etName, etLastName;
    private Button btn;
    private ImageView img;
private RadioButton r1,r2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvWelcome = findViewById(R.id.textView);
        etName = findViewById(R.id.textName);
        etLastName = findViewById(R.id.editTextLast);
        btn = findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                String newlabel = "Welcome";
                String name = etName.getText().toString();
                String lastname = etLastName.getText().toString();
                if (!(name.isEmpty()) && !(lastname.isEmpty())) {
                    newlabel += " "+name;
                    newlabel += " " + lastname;
                    tvWelcome.setText(newlabel);
                } else {
                    Toast.makeText(MainActivity.this, "please fill in all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });
        img=findViewById(R.id.imageView);
r1=findViewById(R.id.radioButton_left);
r1.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        img.setImageResource(R.drawable.minions_left);
    }
});
r2=findViewById(R.id.radioButton_Right);
        r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                img.setImageResource(R.drawable.minions);

            }
        });;
    }
}