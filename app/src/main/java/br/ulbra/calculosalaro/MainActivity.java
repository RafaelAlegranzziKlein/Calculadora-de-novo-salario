package br.ulbra.calculosalaro;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    RadioGroup rgopcoes;

    Button btcalcular;

    EditText edSalario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edSalario = findViewById(R.id.edtSalario);
        rgopcoes = findViewById(R.id.rgopcoes);
        btcalcular = findViewById(R.id.btnCalcular);
        btcalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double salario = Double.parseDouble(edSalario.getText().toString());
                int op = rgopcoes.getCheckedRadioButtonId();
                double novo_salario = 0;
                if (op == R.id.rb40){
                    novo_salario = salario+(salario*0.4);
                } else if (op == R.id.rb50) {
                    novo_salario = salario+(salario*0.5);
                }else{
                    novo_salario = salario + (salario * 0.6);
                }
                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("Novo salário");
                dialogo.setMessage("Seu novo salário é : R$"
                        +String.valueOf(novo_salario));
                dialogo.setNeutralButton("OK", null);
                dialogo.show();

            }
        });
    }
}