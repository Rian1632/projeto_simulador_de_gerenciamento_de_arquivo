import java.util.ArrayList;
import java.util.List;

public class SistemaArquivos {
    private Disco disco;
    private List<Arquivo> diretorio;

    public SistemaArquivos() {
        this.disco = new Disco();
        this.diretorio = new ArrayList<>();
    }

    // Cria um arquivo com nome (máx 4 chars) e conteúdo
    public void criarArquivo(String nome, String conteudo) {
        if (nome == null || nome.length() == 0) {
            System.out.println("Erro: nome inválido.");
            return;
        }
        if (nome.length() > 4) {
            System.out.println("Erro: nome do arquivo deve ter no máximo 4 caracteres.");
            return;
        }

        if (buscarArquivo(nome) != null) {
            System.out.println("Erro: já existe um arquivo com esse nome.");
            return;
        }

        int tamanho = conteudo.length();
        if (!disco.temEspaco(tamanho)) {
            System.out.println("Erro: espaço insuficiente no disco.");
            return;
        }

        short inicio = -1;
        short anterior = -1;

        List<Short> blocosAlocados = new ArrayList<>();

        try {
            for (int i = 0; i < tamanho; i++) {
                short indice = disco.alocarBloco(conteudo.charAt(i));
                if (indice == -1) throw new Exception("Espaço insuficiente durante alocação.");

                blocosAlocados.add(indice);

                if (inicio == -1) inicio = indice;
                if (anterior != -1) {
                    disco.getBloco(anterior).setProximo(indice);
                }
                anterior = indice;
            }

            diretorio.add(new Arquivo(nome, inicio));
            System.out.println("Arquivo \"" + nome + "\" criado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao criar arquivo: " + e.getMessage());
            // rollback: libera blocos já alocados
            for (short i : blocosAlocados) {
                disco.liberarBloco(i);
            }
        }
    }

    // Lê e imprime o conteúdo de um arquivo (arquivo em si)
    public void imprimirArquivo(String nome) {
        Arquivo arq = buscarArquivo(nome);
        if (arq == null) {
            System.out.println("Erro: arquivo não encontrado.");
            return;
        }

        short atual = arq.getInicio();
        StringBuilder conteudo = new StringBuilder();

        System.out.println("\n--- Imprimindo arquivo \"" + nome + "\" ---");
        while (atual != -1) {
            Bloco bloco = disco.getBloco(atual);
            conteudo.append(bloco.getDado());
            atual = bloco.getProximo();
        }
        System.out.println("Conteúdo: " + conteudo + "\n");
    }

    // Lê o conteúdo e mostra detalhe por bloco (útil pra depuração)
    public void lerArquivo(String nome) {
        Arquivo arq = buscarArquivo(nome);
        if (arq == null) {
            System.out.println("Erro: arquivo não encontrado.");
            return;
        }

        short atual = arq.getInicio();
        StringBuilder conteudo = new StringBuilder();

        System.out.println("\n--- Lendo arquivo \"" + nome + "\" (detalhado) ---");
        while (atual != -1) {
            Bloco bloco = disco.getBloco(atual);
            conteudo.append(bloco.getDado());
            System.out.println("Bloco " + atual + " → Dado: '" 
                + (bloco.getDado() == '\0' ? ' ' : bloco.getDado()) 
                + "' | Próximo: " + bloco.getProximo());
            atual = bloco.getProximo();
        }

        System.out.println("Conteúdo reconstruído: " + conteudo + "\n");
    }

    // Exclui um arquivo e libera seus blocos
    public void excluirArquivo(String nome) {
        Arquivo arq = buscarArquivo(nome);
        if (arq == null) {
            System.out.println("Erro: arquivo não encontrado.");
            return;
        }

        short atual = arq.getInicio();
        while (atual != -1) {
            Bloco bloco = disco.getBloco(atual);
            short prox = bloco.getProximo();
            disco.liberarBloco(atual);
            atual = prox;
        }

        diretorio.remove(arq);
        System.out.println("Arquivo \"" + nome + "\" excluído e blocos liberados!");
    }

    // Lista os arquivos do diretório (resumido)
    public void listarArquivos() {
        if (diretorio.isEmpty()) {
            System.out.println("Diretório vazio.");
            return;
        }

        System.out.println("\n--- Diretório (resumido) ---");
        for (Arquivo a : diretorio) {
            System.out.println("Nome: " + a.getNome() + " | Bloco inicial: " + a.getInicio());
        }
        System.out.println("---------------------------\n");
    }

    // Imprime a tabela de diretório detalhada (nome + início + tamanho em blocos)
    public void imprimirTabelaDiretorio() {
        if (diretorio.isEmpty()) {
            System.out.println("Diretório vazio.");
            return;
        }
        System.out.println("\n--- Tabela de Diretório (detalhada) ---");
        for (Arquivo a : diretorio) {
            int tamanho = 0;
            short atual = a.getInicio();
            while (atual != -1) {
                tamanho++;
                atual = disco.getBloco(atual).getProximo();
            }
            System.out.println("Nome: " + a.getNome() + " | Início: " + a.getInicio() + " | Tamanho (blocos): " + tamanho);
        }
        System.out.println("----------------------------------------\n");
    }

    // Imprime índices de blocos vazios (índices atualmente livres)
    public void imprimirIndicesVazios() {
        System.out.println("\n--- Índices de Blocos Vazios ---");
        boolean any = false;
        for (int i = 0; i < 32; i++) {
            Bloco b = disco.getBloco((short)i);
            if (b.getDado() == '\0') {
                System.out.print(i + " ");
                any = true;
            }
        }
        if (!any) System.out.print("(nenhum bloco vazio)");
        System.out.println("\n---------------------------------\n");
    }

    // Busca um arquivo pelo nome (case-insensitive)
    private Arquivo buscarArquivo(String nome) {
        for (Arquivo a : diretorio) {
            if (a.getNome().equalsIgnoreCase(nome)) return a;
        }
        return null;
    }

    // Mostra o estado do disco (delegando para Disco)
    public void mostrarDisco() {
        disco.imprimirDisco();
    }

    // Getters auxiliares
    public Disco getDisco() {
        return disco;
    }

    public List<Arquivo> getDiretorio() {
        return diretorio;
    }
}
