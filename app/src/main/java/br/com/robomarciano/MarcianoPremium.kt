package br.com.robomarciano


import java.util.Locale

class MarcianoPremium(private val acaoPersonalizada: AcaoUsuario) {
    private var nomeUsuario = ""
    private var ultimaMensagem = ""
    private var ultimaResposta = ""
    private var totalInteracoes = 0

    fun definirNome(nome: String) {
        nomeUsuario = nome
    }

    fun responda(
        frase: String,
        valor1: Double? = null,
        valor2: Double? = null
    ): String {

        totalInteracoes++
        val texto = frase.trim()
        ultimaMensagem = texto

        if (texto.equals("agir", ignoreCase = true)) {

            acaoPersonalizada.executar()

            // Salva a resposta.
            ultimaResposta = "É pra já $nomeUsuario!"

            // Retorna a resposta.
            return ultimaResposta
        }

        if (texto.equals("some", ignoreCase = true)) {
            if (valor1 != null && valor2 != null) {
                val resultado = valor1 + valor2
                ultimaResposta = "Essa eu sei: $resultado"
                return ultimaResposta
            }
        }

        if (texto.equals("subtraia", ignoreCase = true)) {

            if (valor1 != null && valor2 != null) {
                val resultado = valor1 - valor2
                ultimaResposta = "Essa eu sei: $resultado"
                return ultimaResposta
            }
        }

        if (texto.equals("multiplique", ignoreCase = true)) {

            if (valor1 != null && valor2 != null) {
                val resultado = valor1 * valor2
                ultimaResposta = "Essa eu sei: $resultado"
                return ultimaResposta
            }
        }

        if (texto.equals("divida", ignoreCase = true)) {

            if (valor1 != null && valor2 != null) {
                if (valor2 == 0.0) {
                    ultimaResposta = "Não é possível dividir por zero $nomeUsuario"
                    return ultimaResposta
                }
                val resultado = valor1 / valor2
                ultimaResposta = "Essa eu sei: $resultado"
                return ultimaResposta
            }
        }

        if (texto.isEmpty()) {
            ultimaResposta = "Não me incomode $nomeUsuario"
            return ultimaResposta
        }

        val ehPergunta = texto.endsWith("?")
        val ehGrito = texto.any { it.isLetter() } && texto == texto.uppercase(Locale.getDefault())

        if (ehPergunta && ehGrito) {
            ultimaResposta = "Relaxa, $nomeUsuario eu sei o que estou fazendo!"
            return ultimaResposta
        }

        if (ehGrito) {
            ultimaResposta = "Opa! Calma aí $nomeUsuario!"
            return ultimaResposta
        }

        if (ehPergunta) {
            ultimaResposta = "Certamente $nomeUsuario"
            return ultimaResposta
        }

        if (
            Regex("\\beu\\b", RegexOption.IGNORE_CASE)
                .containsMatchIn(texto)
        ) {
            ultimaResposta = "A responsabilidade é sua $nomeUsuario"
            return ultimaResposta
        }

        ultimaResposta = "Tudo bem, como quiser $nomeUsuario"
        return ultimaResposta
    }

    fun despedida() {
        println("Até logo, $nomeUsuario!")
        println("Última mensagem enviada:")
        println(ultimaMensagem)
        println("Última resposta do Marciano:")
        println(ultimaResposta)
        println("$nomeUsuario, nós interagimos $totalInteracoes vezes")
    }
}

