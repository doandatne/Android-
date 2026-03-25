package com.dcht24.listviewdemo;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.content.*;
public class AActivity extends AppCompatActivity {
    Button btnNext;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_aactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnNext = findViewById(R.id.btnNext);
        btnNext.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                Intent intent = new Intent(AActivity.this, BActivity.class);
                int age = 30;
                String name ="Nguyen Van A";
                Bundle b = new Bundle();
                b.putInt("age", age);
                b.putString("name", name);

                Football football = new Football("Nguyễn Văn A", "Ha Noi", R.drawable.cong_phuong, R.drawable.co_hagl);
             //   b.putSerializable("fooball", Football);
                intent.putExtra("bundle", b);
                startActivity(intent);

            }

        });

    }























}