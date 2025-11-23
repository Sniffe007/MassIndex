package com.example.massa;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
EditText massa,Height;
TextView result;
Button Button_ves;
    private View sumButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        massa = findViewById(R.id.massa);
        Height = findViewById(R.id.Height);
        Button_ves = findViewById(R.id.Button_ves);
        result = findViewById(R.id.result);


       Button_ves.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               double a = Double.parseDouble(massa.getText().toString());
               double b = Double.parseDouble(Height.getText().toString());
               double s = a/((b/100)*(b/100));
               String res = Double.toString(s) ;
               result.setText(res);

           }
       });

    }
}