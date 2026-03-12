public class TimeDeFutebol {
    String nome;
    String nomeJogador;
    int numeroDeTitulos;

    
    public TimeDeFutebol(String nome, String nomeJogador, int numeroDeTitulos) {
        this.nome = nome;
        this.nomeJogador = nomeJogador;
        this.numeroDeTitulos = numeroDeTitulos;
    }

    public void imprimirDados() {
        System.out.println("Nome do Time: " + nome);
        System.out.println("Nome do Jogador: " + nomeJogador);
        System.out.println("Número de Títulos: " + numeroDeTitulos);
    }
}