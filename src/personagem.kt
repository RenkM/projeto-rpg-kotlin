// Importa uma ferramenta pronta da linguagem que nos permite gerar números aleatórios (como rolar dados em um jogo de tabuleiro)
import kotlin.random.Random

// 'open' permite que esta classe sirva de base (classe mãe) para que outras classes (filhas) herdem suas características
open class Personagem(
    // 'val' significa que o nome é um valor fixo e não pode ser alterado depois que o personagem nascer
    val nome: String,
    // 'var' significa que a força é uma variável e pode aumentar ou diminuir durante o jogo
    var forca: Int,
    // 'var' significa que a velocidade do personagem pode mudar no decorrer da partida
    var velocidade: Int,
    // 'var' significa que a vida do personagem pode subir (curar) ou descer (tomar dano)
    var vida: Int,
) {

    // 'fun' define uma função, ou seja, uma ação que o personagem sabe fazer. Aqui ele aprende a atacar um inimigo.
    fun atacar(inimigo: Personagem) {
        // Cria um número aleatório de 1 a 10 para simular a "sorte" no momento do ataque
        val bonusForca: Int = Random.nextInt(1, 11)
        // Soma a força base do personagem com a sorte que ele tirou nos dados
        val forcaTotal = forca + bonusForca

        // Mostra na tela uma mensagem dizendo quem atacou e quanto de dano conseguiu causar
        println("O $nome fez um ataque com $forcaTotal ponto(s) de dano")
        // Pega a vida do inimigo e subtrai o valor total do ataque que acabamos de calcular
        inimigo.vida -= forcaTotal
        // Mostra na tela como ficou a vida do inimigo após apanhar
        println("A vida atual do ${inimigo.nome} é de ${inimigo.vida} ponto(s)")
    }

    // Função que define como o personagem tenta se defender ou desviar de um ataque de outro inimigo
    fun defender(heroi: Personagem, inimigo: Personagem) {
        // Sorteia um número de 1 a 10 para ajudar na velocidade do herói (uma dose de sorte)
        val bonusVelocidadeHeroi = Random.nextInt(1, 11)
        // Soma a velocidade base do herói com a sorte que ele acabou de tirar
        val velocidadeTotalHeroi = velocidade + bonusVelocidadeHeroi

        // Sorteia um número de 1 a 10 para testar a sorte do inimigo também
        val bonusVelocidadeInimigo = Random.nextInt(1, 11)
        // Soma a velocidade base do inimigo com a sorte sorteada para ele
        val velocidadeTotalInimigo = inimigo.velocidade + bonusVelocidadeInimigo

        // Compara os resultados: se a velocidade total do herói for maior que a do inimigo...
        if(velocidadeTotalHeroi > velocidadeTotalInimigo) {
            // ... o herói consegue ser mais rápido, desvia do golpe e sai ileso
            println("O $nome conseguiu desviar do golpe")
            // Caso contrário (se o inimigo for mais rápido ou der empate)...
        } else {
            // ... o inimigo consegue ser mais rápido e executa o ataque contra o herói
            inimigo.atacar(heroi)
        }
    }

    // A palavra 'open' aqui permite que as classes filhas modifiquem (sobrescrevam) o que este poder faz
    open fun usarPoder(inimigo: Personagem) {
        // Mensagem padrão que aparece caso um personagem comum tente usar um poder mágico sem ter um
        println("O $nome tentou usar um poder que não existe! Dale cajadada na cara dele.")
        // O inimigo zomba da tentativa falha na tela
        println("${inimigo.nome}: Deve ser drogado!")
    }
}