public class Disco {
    private Bloco[] blocos = new Bloco[32];
    private short livre = 0;
    private short espacoLivre = 32;

 public Disco() {
    
    for (short i = 0; i < 32; i++) {   
        blocos[i] = new Bloco('\0');
        if (i < 31) {
            blocos[i].setProximo((short) (i + 1));
        } else {
            blocos[i].setProximo((short) -1); 
        }
    }
    }

    public boolean temEspaco(int tamanhoArquivo) {
        return espacoLivre >= tamanhoArquivo;
    }

    public short alocarBloco(char dado) {
        if (livre == -1) {
        return -1;}
        
        short atual = livre;
        livre = blocos[livre].getProximo();
        blocos[atual].setDado(dado);
        blocos[atual].setProximo((short) -1);
        espacoLivre--;
        return atual;
    }

    public void liberarBloco(short indice) {
        blocos[indice].setDado('\0');
        blocos[indice].setProximo(livre);
        livre = indice;
        espacoLivre++;
    }

    public Bloco getBloco(short indice) {
        return blocos[indice];
    }

    public short getLivre() {
        return livre;
    }

    public short getEspacoLivre() {
        return espacoLivre;
    }

    public void imprimirDisco() {
        System.out.println("\n--- Estado do Disco ---");
        for (int i = 0; i < blocos.length; i++) {
            System.out.printf("Bloco %02d | Dado: %s | Próximo: %d\n",
                i,
                blocos[i].getDado() == '\0' ? " " : blocos[i].getDado(),
                blocos[i].getProximo()
            );
        }
        System.out.println("------------------------");
        System.out.println("Bloco livre inicial: " + livre);
        System.out.println("Espaço livre total: " + espacoLivre + " blocos\n");
    }
}
