package br.com.robomarciano

object Historico {

    private val mensagens = mutableListOf<String>()

    fun adicionar(msg: String) {
        mensagens.add(msg)
    }

    fun listar(): List<String> {
        return mensagens
    }
}