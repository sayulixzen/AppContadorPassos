package br.ulbra.appcontadorpassos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTxtQuantidade;
    private RadioButton btnCurto, btnMedio, btnLongo;
    private CheckBox checkBoxCorrida;
    private Button btnCalcular;
    private TextView txtResultado;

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

        editTxtQuantidade = findViewById(R.id.editTxtQuantidade);
        btnCurto = findViewById(R.id.btnCurto);
        btnMedio = findViewById(R.id.btnMedio);
        btnLongo = findViewById(R.id.btnLongo);
        checkBoxCorrida = findViewById(R.id.checkBox);
        btnCalcular = findViewById(R.id.btnCalcular);
        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularDistancia();
            }
        });
    }

    private void calcularDistancia() {
        String qtdPassosStr = editTxtQuantidade.getText().toString();

        if (qtdPassosStr.isEmpty()) {
            Toast.makeText(this, "Por favor, insira a quantidade de passos.", Toast.LENGTH_SHORT).show();
            return;
        }

        double passos = Double.parseDouble(qtdPassosStr);
        double tamanhoPasso = 0.0;

        if (btnCurto.isChecked()) {
            tamanhoPasso = 0.5;
        } else if (btnMedio.isChecked()) {
            tamanhoPasso = 0.7;
        } else if (btnLongo.isChecked()) {
            tamanhoPasso = 1.0;
        } else {

            Toast.makeText(this, "Por favor, selecione o tamanho do passo.", Toast.LENGTH_SHORT).show();
            return;
        }

        double distanciaTotal = passos * tamanhoPasso;

        if (checkBoxCorrida.isChecked()) {
            distanciaTotal = distanciaTotal * 1.10;
        }

        txtResultado.setText(String.format("Distância percorrida: %.2fm", distanciaTotal));
    }
}