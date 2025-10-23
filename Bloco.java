public class Bloco {
    private char dado;      // 16 bits de dados
    private short proximo;  // 16 bits de ponteiro (índice no disco ou -1 se for nulo)

    public Bloco(char dado) {
        this.dado = dado;
        this.proximo = -1; // sem próximo inicialmente
    }

    public char getDado() {
        return dado;
    }
    public void setDado(char dado) {
        this.dado = dado;
    }

    public short getProximo() {
        return proximo;
    }

    public void setProximo(short proximo) {
        this.proximo = proximo;
    }
}

