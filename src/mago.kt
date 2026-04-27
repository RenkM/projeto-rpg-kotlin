// Criando a classe filha Mago no seu próprio arquivo. Ela também herda as características da classe Personagem.
class mago(
    // Recebe o nome do mago
    nome: String,
    // Recebe a força do mago
    forca: Int,
    // Recebe a velocidade do mago
    velocidade: Int,
    // Recebe a vida do mago
    vida: Int,
    // Cria um atributo novo e exclusivo que só o Mago tem: Magia
    var magia: Int
// Informa ao código que o Mago é uma extensão de Personagem e preenche os dados necessários da classe mãe
) : Personagem(nome, forca, velocidade, vida) {

    // 'override' substitui o comportamento padrão da função usarPoder por um feitiço de mago
    override fun usarPoder(inimigo: Personagem) {
        // Conforme a regra, somamos a Força, a Vida e a Magia do mago para criar um feitiço devastador
        val poderTotal = forca + vida + magia

        // Avisa os jogadores que o mago conjurou uma magia combinando todos os seus atributos
        println("O mago $nome canalizou sua essência e lançou um feitiço de $poderTotal de dano!")
        // Aplica o dano massivo subtraindo o valor total diretamente da vida do inimigo alvo
        inimigo.vida -= poderTotal
        // Atualiza na tela o status crítico em que o inimigo se encontra
        println("A vida do inimigo ${inimigo.nome} despencou para ${inimigo.vida}")
    }
}