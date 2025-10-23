public class Arquivo {
    private String nome;
    private short inicio;

    public Arquivo(String nome, short inicio) {
        this.nome = nome;
        this.inicio = inicio;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public short getInicio() {
        return inicio;
    }

    public void setInicio(short inicio) {
        this.inicio = inicio;
    }
}
