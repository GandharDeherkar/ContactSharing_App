package com.v2v.contactsharingg;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btn_1;

    EditText phone_noET,nameET,gmailET;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        nameET = findViewById(R.id.username);
        phone_noET = findViewById(R.id.Email);
        gmailET = findViewById(R.id.pass);

        btn_1 = findViewById(R.id.signup_btn);

        btn_1.setOnClickListener((View v)->{
            String name = nameET.getText().toString();
            String phone = phone_noET.getText().toString();
            String gmail = gmailET.getText().toString();
//Intent i= new Intent(this,conformationActivity.class);
//i.putExtra("username",name);
//i.putExtra("phone",phone);
//i.putExtra("email",gmail);
String msg = "\n name:"+name +" \nphone"+phone +"\n email"+gmail;
Intent i=new Intent(Intent.ACTION_SEND);
i.setType("text/plain");
i.putExtra(Intent.EXTRA_TEXT,msg);
startActivity(Intent.createChooser(i,"share contacted"));
        });
    }
}