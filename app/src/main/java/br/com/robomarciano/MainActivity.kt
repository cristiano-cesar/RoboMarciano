package br.com.robomarciano

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var edtMensagem: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMensagem = findViewById(R.id.edtMensagem)

        val btnEnviar = findViewById<Button>(R.id.btnEnviar)
        val btnHistorico = findViewById<Button>(R.id.btnHistorico)

        btnEnviar.setOnClickListener {

            val mensagem = edtMensagem.text.toString()

            Historico.adicionar(mensagem)

            if (
                mensagem.equals("some", true) ||
                mensagem.equals("subtraia", true) ||
                mensagem.equals("multiplique", true) ||
                mensagem.equals("divida", true)
            ) {

                val intent =
                    Intent(this, OperacaoActivity::class.java)

                intent.putExtra("comando", mensagem)

                startActivity(intent)

            } else {

                val intent =
                    Intent(this, RespostaActivity::class.java)

                intent.putExtra("mensagem", mensagem)

                startActivity(intent)
            }
        }

        btnHistorico.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    HistoricoActivity::class.java
                )
            )
        }
    }

    override fun onResume() {
        super.onResume()

        edtMensagem.setText("")
    }
}