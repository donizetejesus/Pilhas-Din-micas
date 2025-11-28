
class NoURL {
    String url; 
    NoURL proximo;
    public NoURL(String url) {
        this.url = url;
        this.proximo = null;
    }
}


class PilhaHistorico {
    private NoURL topo; 

    public PilhaHistorico() {
        this.topo = null;
    }

    
    public boolean estaVazia() {
        return topo == null;
    }

    
    public void empilhar(String url) {
        NoURL novoNo = new NoURL(url);
        novoNo.proximo = topo;
        topo = novoNo;       
        System.out.println(" Visitando: " + url);
    }

    
    public String desempilhar() {
        if (estaVazia()) {
            throw new RuntimeException("O histórico está vazio. Não é possível voltar.");
        }
        String urlRemovida = topo.url;
        topo = topo.proximo; 
        return urlRemovida;
    }


    public String topo() {
        if (estaVazia()) {
            return "Nenhuma página no histórico (Pilha Vazia)";
        }
        return topo.url;
    }

    
    public void exibirHistorico() {
        if (estaVazia()) {
            System.out.println("O histórico de navegação está vazio.");
            return;
        }
        NoURL atual = topo;
        int posicao = 1;
        System.out.println("\n--- Histórico de Navegação (Topo para Base) ---");
        
        while (atual != null) {
            String status = (posicao == 1) ? "(Página Atual)" : "";
            System.out.printf("[%d] %s %s\n", posicao++, atual.url, status);
            atual = atual.proximo;
        }
        System.out.println("----------------------------------------------");
    }

   
    public void limparHistorico() {
        topo = null;
        System.out.println("🧹 Histórico de navegação limpo com sucesso!");
    }
}