package br.com.robomarciano

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HistoricoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_historico)

        val lista =
            findViewById<ListView>(R.id.listaHistorico)

        val adapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                Historico.listar()
            )

        lista.adapter = adapter

        lista.setOnItemClickListener { _, _, position, _ ->

            val mensagem =
                Historico.listar()[position]

            val intent =
                Intent(
                    this,
                    RespostaActivity::class.java
                )

            intent.putExtra(
                "mensagem",
                mensagem
            )

            startActivity(intent)
        }
    }
}