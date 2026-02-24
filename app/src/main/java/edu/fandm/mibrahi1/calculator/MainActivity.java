package edu.fandm.mibrahi1.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        ButtonBackend bb = new ButtonBackend();

        int[] button_ids = new int[]{
                R.id.btn0,
                R.id.btn1,
                R.id.btn2,
                R.id.btn3,
                R.id.btn4,
                R.id.btn5,
                R.id.btn6,
                R.id.btn7,
                R.id.btn8,
                R.id.btn9,

                R.id.btnAdd,
                R.id.btnSubtract,
                R.id.btnMultiply,
                R.id.btnDivide,

                R.id.btnDecimal,
                R.id.btnOpenParen,
                R.id.btnCloseParen,
                R.id.btnPower
        };

        for ( int id: button_ids) {
            Button b = findViewById(id);
            b.setOnClickListener(bb);
        }

        Button cl = (Button) findViewById(R.id.btnClear);
        cl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TextView tv = findViewById(R.id.screen);
                tv.setText("");
            }
        });

        Button hist = findViewById(R.id.btnHistory);
        hist.setOnClickListener(v -> {
            Intent i = new Intent(getApplicationContext(), HistoryList.class);
            startActivity(i);
        });

        Button enter = (Button) findViewById(R.id.btnEnter);
        enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    View parent = (View) v.getRootView();

                    TextView tv = parent.findViewById(R.id.screen);

                    Button b = (Button) v;
                    String input = b.getText().toString();
                    String expr = tv.getText().toString();
                    double result = Calculator.calculate(expr);
                    tv.setText(String.valueOf(result));
                } catch (Exception e) {
                    Toast.makeText(v.getContext(), "Invalid expression", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}