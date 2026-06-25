package br.com.robomarciano

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OperacaoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_operacao)

        val comando =
            intent.getStringExtra("comando") ?: ""

        val edt1 =
            findViewById<EditText>(R.id.edtValor1)

        val edt2 =
            findViewById<EditText>(R.id.edtValor2)

        val btn =
            findViewById<Button>(R.id.btnCalcular)

        btn.setOnClickListener {

            try {
                val valor1 =
                    edt1.text.toString().toDouble()

                val valor2 =
                    edt2.text.toString().toDouble()

                val intent =
                    Intent(this, RespostaActivity::class.java)

                intent.putExtra("mensagem", comando)
                intent.putExtra("valor1", valor1)
                intent.putExtra("valor2", valor2)

                startActivity(intent)
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Por favor, insira valores numéricos válidos!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}