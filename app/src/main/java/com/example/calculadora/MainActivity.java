package com.example.calculadora;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fathzer.soft.javaluator.DoubleEvaluator;

public class MainActivity extends AppCompatActivity {
    private TextView tvRes; // mostrar el resultat
    private final StringBuilder expressio = new StringBuilder(); // ex: "33+5+15")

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

        tvRes = findViewById(R.id.tvRes);

        // === Botones numéricos ===
        Button btn0 = findViewById(R.id.btn_cer);
        Button btn1 = findViewById(R.id.btn_uno);
        Button btn2 = findViewById(R.id.btn_dos);
        Button btn3 = findViewById(R.id.btn_tre);
        Button btn4 = findViewById(R.id.btn_cua);
        Button btn5 = findViewById(R.id.btn_cin);
        Button btn6 = findViewById(R.id.btn_sei);
        Button btn7 = findViewById(R.id.btn_sie);
        Button btn8 = findViewById(R.id.btn_och);
        Button btn9 = findViewById(R.id.btn_nue);

        // === Botones de operaciones ===
        Button btnMas = findViewById(R.id.btn_mas);
        Button btnMenos = findViewById(R.id.btn_men);
        Button btnMul = findViewById(R.id.btn_mul);
        Button btnDiv = findViewById(R.id.btn_div);

        // === Botones especiales ===
        Button btnIgual = findViewById(R.id.btn_igu);
        Button btnBorrar = findViewById(R.id.btn_bor);
        Button btnSuprimir = findViewById(R.id.btn_sup);

        // Listeners numéricos
        btn0.setOnClickListener(v -> afegirNum("0"));
        btn1.setOnClickListener(v -> afegirNum("1"));
        btn2.setOnClickListener(v -> afegirNum("2"));
        btn3.setOnClickListener(v -> afegirNum("3"));
        btn4.setOnClickListener(v -> afegirNum("4"));
        btn5.setOnClickListener(v -> afegirNum("5"));
        btn6.setOnClickListener(v -> afegirNum("6"));
        btn7.setOnClickListener(v -> afegirNum("7"));
        btn8.setOnClickListener(v -> afegirNum("8"));
        btn9.setOnClickListener(v -> afegirNum("9"));

        // Listeners de operaciones
        btnMas.setOnClickListener(v -> afegirOperador("+"));
        btnMenos.setOnClickListener(v -> afegirOperador("-"));
        btnMul.setOnClickListener(v -> afegirOperador("*")); // en javaluator es "*"
        btnDiv.setOnClickListener(v -> afegirOperador("/")); // en javaluator es "/"

        // Listener borrar ⌫
        btnBorrar.setOnClickListener(v -> {
            if (expressio.length() > 0) {
                expressio.deleteCharAt(expressio.length() - 1);
            }
            actualitzar();
        });

        // Listener suprimir C
        btnSuprimir.setOnClickListener(v -> {
            if (expressio.length() > 0) {
                expressio.delete(0, expressio.length());
            }
            actualitzar();
        });
        // Listener igual
        btnIgual.setOnClickListener(v -> evaluar());
        actualitzar();
    }
    private void afegirNum(String c) {
        expressio.append(c);
        actualitzar();
    }
    private void afegirOperador(String op) {
        // Permetre operador només si no és el primer caràcter
        if (expressio.length() > 0) {
            char last = expressio.charAt(expressio.length() - 1);
            // evitar "++", "--", etc.
            if ("+-*/".indexOf(last) == -1) {
                expressio.append(op);
            }
        }
        actualitzar();
    }
    private void evaluar() {
        // https://mvnrepository.com/artifact/com.fathzer/javaluator
        // https://github.com/fathzer/javaluator  3.0.6
        // "(2^3-1)*sin(pi/4)/ln(pi^2)" = 2.1619718020347976
        try {
            DoubleEvaluator evaluator = new DoubleEvaluator();
            Double result = evaluator.evaluate(expressio.toString());
            // Mostrar como entero si es un número exacto para que el resultado de 5+5 no sea 10.0
            if (result == Math.floor(result) && !Double.isInfinite(result)) {
                tvRes.setText(String.valueOf(result.intValue()));
                expressio.setLength(0);
                expressio.append(result.intValue());
            } else {
                tvRes.setText(result.toString());
                expressio.setLength(0);
                expressio.append(result.toString());
            }
        } catch (Exception e) {
            tvRes.setText("Error");
            expressio.setLength(0);
        }
    }
    private void actualitzar() {
        if (expressio.length() == 0) {
            tvRes.setText("0");
        } else {
            tvRes.setText(expressio.toString());
        }
    }
}
