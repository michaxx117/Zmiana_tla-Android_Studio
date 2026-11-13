package com.example.a1311;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    protected static ArrayList<Integer> lista;
    private Button button1, button2, buttonNastepny;
    private int ktorezdjecie = 0;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        imageView = findViewById(R.id.imageView1);
        buttonNastepny = findViewById(R.id.buttonNastepny);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        View widok = findViewById(R.id.main);
        lista();
        pokazZdjecie(ktorezdjecie);
        buttonNastepny.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ktorezdjecie++;
                        if (ktorezdjecie >= lista.size()){
                            ktorezdjecie = 0;
                        }
                        pokazZdjecie(ktorezdjecie);
                    }
                }
        );

        button1.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        widok.setBackgroundColor(Color.YELLOW);
                    }
                }
        );
        button2.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        widok.setBackgroundColor(Color.BLACK);
                    }
                }
        );





    }
    private void pokazZdjecie (int ktore){
        imageView.setImageResource(lista.get(ktore));
    }
    private void lista(){
            lista = new ArrayList<>();
            lista.add(R.drawable.z1);
            lista.add(R.drawable.z2);
            lista.add(R.drawable.z3);
            lista.add(R.drawable.z4);
    }
}