// Criando a classe filha Guerreiro no seu próprio arquivo. Ela herda as características da classe Personagem.
class guerreiro(
    // Recebe o nome do guerreiro ao ser criado
    nome: String,
    // Recebe a força do guerreiro ao ser criado
    forca: Int,
    // Recebe a velocidade do guerreiro ao ser criado
    velocidade: Int,
    // Recebe a vida do guerreiro ao ser criado
    vida: Int,
    // Cria um atributo novo e exclusivo que só o Guerreiro tem: Defesa
    var defesa: Int
// O ' : Personagem(...)' indica que o Guerreiro faz parte da família Personagem e repassa os dados básicos para a classe mãe
) : Personagem(nome, forca, velocidade, vida) {

    // 'override' significa "sobrescrever". O Guerreiro está trocando o poder inútil da classe mãe por um poder próprio
    override fun usarPoder(inimigo: Personagem) {
        // Seguindo a regra de que sempre que sofrer dano, desconta da defesa.
        // Simulamos aqui o impacto do dano base do inimigo ao ativar a postura de poder do guerreiro.
        val danoSofrido = inimigo.forca

        // Se a armadura (defesa) do guerreiro for mais resistente ou igual ao dano que ele está recebendo...
        if (defesa >= danoSofrido) {
            // ... o dano é subtraído apenas da defesa, e a vida do guerreiro fica intacta
            defesa -= danoSofrido
            // Informa ao jogador que o guerreiro conseguiu bloquear usando o escudo/armadura
            println("O guerreiro $nome ativou sua postura defensiva e suportou o impacto! Defesa restante: $defesa")
            // Se o golpe for tão forte que ultrapassa o valor da defesa...
        } else {
            // ... calcula quanto de dano vai "vazar" para a vida real depois que a defesa quebrar
            val danoRestante = danoSofrido - defesa
            // A defesa não aguentou e foi totalmente destruída (zerada)
            defesa = 0
            // O dano que vazou da armadura agora machuca diretamente a vida do guerreiro
            vida -= danoRestante
            // Informa ao jogador que a armadura cedeu e o personagem se feriu
            println("A defesa de $nome foi quebrada e ele sofreu $danoRestante de dano no corpo! Vida restante: $vida")
        }
    }
}