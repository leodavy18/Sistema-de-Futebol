
public class Premiacao {

    private String nomePremiacao;
    private String ano;

    public Premiacao(String nomePremiacao, String ano) {
        this.nomePremiacao = nomePremiacao;
        this.ano = ano;
    }

    public String getNomePremiacao() {
        return nomePremiacao;
    }

    public void setNomePremiacao(String nomePremiacao) {
        this.nomePremiacao = nomePremiacao;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }
}
