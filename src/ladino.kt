// Importa a ferramenta de números aleatórios, pois o Ladino usa sorte em seu poder (como está em um arquivo separado, precisamos importar de novo)
import kotlin.random.Random

// Criando a classe filha Ladino no seu próprio arquivo. Ela herda as características da classe Personagem.
class Ladino(
    // Recebe o nome do ladino
    nome: String,
    // Recebe a força do ladino (que ele quase não usa)
    forca: Int,
    // Recebe a velocidade do ladino
    velocidade: Int,
    // Recebe a vida do ladino
    vida: Int,
    // Cria um atributo novo e exclusivo que só o Ladino tem: Sagacidade (esperteza)
    var sagacidade: Int
// O ' : Personagem(...)' conecta esta classe com a classe principal e envia os dados base
) : Personagem(nome, forca, velocidade, vida) {

    // 'override' descarta o poder padrão e implementa a habilidade furtiva do Ladino
    override fun usarPoder(inimigo: Personagem) {
        // O ladino ignora os músculos, usando exclusivamente seu intelecto (Sagacidade) no lugar da Força bruta
        val forcaDoAtaque = sagacidade

        // Sorteia um número de 1 a 10 para simular a chance de acertar um ponto vital (sorte)
        val bonus = Random.nextInt(1, 11)
        // Soma a sagacidade do ladino com a sorte dos dados para chegar ao dano do golpe baixo
        val ataqueTotal = forcaDoAtaque + bonus

        // Mostra na tela que o ladino usou sua astúcia para enganar e golpear o inimigo
        println("O ladino $nome usou um truque sujo com sua sagacidade, causando $ataqueTotal de dano!")
        // Retira os pontos de vida do inimigo equivalentes ao dano calculado
        inimigo.vida -= ataqueTotal
        // Mostra a situação do inimigo após o ataque sorrateiro
        println("A vida do inimigo ${inimigo.nome} agora é ${inimigo.vida}")
    }
}