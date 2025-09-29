package com.example.mohamedy;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;

import java.security.PrivateKey;

public class MainActivity extends AppCompatActivity {
    private EditText etName , etLastName ;
    private Button button ;
    private TextView tvWelcome ;
    private ImageView img;

    private RadioButton RadioLeft,RadioRight;
    private SeekBar sekFont;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etName = findViewById(R.id.editTextText);
        etLastName = findViewById(R.id.editTextText2);
        tvWelcome =  findViewById(R.id.textView);
        img=findViewById(R.id.imageView2);
        RadioLeft=findViewById(R.id.radioButton);
        RadioRight=findViewById(R.id.radioButton2);
        RadioLeft.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v){
           img.setImageResource(R.drawable.chat_gbt_white)     ;
            }
        });
        RadioRight.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                img.setImageResource(R.drawable.black)     ;
            }
        });
        sekFont = findViewById(R.id.seekBar);
        sekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    tvWelcome.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newLabel ="Welcome ";
               String name=etName.getText().toString();
                String lastName=etLastName.getText().toString();
                if(!(name.isEmpty())&&!(lastName.isEmpty())){
                newLabel+=etName.getText().toString();
                newLabel+=" "+etLastName.getText().toString();
                tvWelcome.setText(newLabel);
            }
            else
            {
                Toast.makeText(MainActivity.this,"please insert your full name",Toast.LENGTH_LONG).show();}}
        });



    }
}