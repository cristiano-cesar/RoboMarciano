package br.com.robomarciano

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RespostaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_resposta)

        val txt =
            findViewById<TextView>(R.id.txtResposta)

        val robo = MarcianoPremium(
            object : AcaoUsuario {
                override fun executar() {
                }
            }
        )

        robo.definirNome("Usuário")

        val mensagem =
            intent.getStringExtra("mensagem") ?: ""

        val valor1 =
            intent.getDoubleExtra("valor1", 0.0)

        val valor2 =
            intent.getDoubleExtra("valor2", 0.0)

        val resposta =

            if (
                mensagem.equals("some", true) ||
                mensagem.equals("subtraia", true) ||
                mensagem.equals("multiplique", true) ||
                mensagem.equals("divida", true)
            ) {
                robo.responda(
                    mensagem,
                    valor1,
                    valor2
                )
            } else {
                robo.responda(mensagem)
            }

        txt.text = resposta

        findViewById<Button>(R.id.btnVoltar)
            .setOnClickListener {

                finish()
            }
    }
}