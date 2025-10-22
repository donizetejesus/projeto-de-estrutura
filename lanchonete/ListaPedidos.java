public class ListaPedidos {

    // Classe interna que representa um nó (pedido)
    static class Pedido {
        int id_pedido;
        String nome_cliente;
        String item;
        int quantidade;
        double valor;
        String tipo; // Urgente, Prioritario, Normal
        Pedido proximo;

        Pedido(int id, String nome, String item, int qtd, double valor, String tipo) {
            this.id_pedido = id;
            this.nome_cliente = nome;
            this.item = item;
            this.quantidade = qtd;
            this.valor = valor;
            this.tipo = tipo;
            this.proximo = null;
        }

        @Override
        public String toString() {
            return "[" + id_pedido + " - " + nome_cliente + " - " + item + " x" + quantidade +
                    " - R$" + String.format("%.2f", valor) + " - " + tipo + "]";
        }
    }

    private Pedido cabeca = null;
    private int tamanho = 0;

    //  Funções básicas
    public boolean estaVazia() { return cabeca == null; }
    public int tamanho() { return tamanho; }
    public Pedido obterCabeca() { return cabeca; }

    //  Inserção no início (Urgente)
    public void inserirUrgente(Pedido novo) {
        novo.valor *= 1.20; // +20%
        novo.proximo = cabeca;
        cabeca = novo;
        tamanho++;
    }

    //  Inserção no fim (Normal)
    public void inserirNormal(Pedido novo) {
        novo.valor *= 1.00; // sem acréscimo
        if (estaVazia()) {
            cabeca = novo;
        } else {
            Pedido atual = cabeca;
            while (atual.proximo != null)
                atual = atual.proximo;
            atual.proximo = novo;
        }
        tamanho++;
    }

    //  Inserção na posição mediana (Prioritário)
    public void inserirPrioritario(Pedido novo) {
        novo.valor *= 1.10; // +10%
        if (estaVazia()) {
            cabeca = novo;
        } else {
            int meio = tamanho / 2;
            Pedido atual = cabeca;
            for (int i = 0; i < meio - 1 && atual.proximo != null; i++)
                atual = atual.proximo;
            novo.proximo = atual.proximo;
            atual.proximo = novo;
        }
        tamanho++;
    }

    //  Remover do início
    public void removerInicio() {
        if (!estaVazia()) {
            cabeca = cabeca.proximo;
            tamanho--;
        }
    }

    // Remover do fim
    public void removerFim() {
        if (estaVazia()) return;
        if (cabeca.proximo == null) cabeca = null;
        else {
            Pedido atual = cabeca;
            while (atual.proximo.proximo != null)
                atual = atual.proximo;
            atual.proximo = null;
        }
        tamanho--;
    }

    //  Remover de uma posição k (0-based)
    public void removerPosicao(int k) {
        if (k < 0 || k >= tamanho) return;
        if (k == 0) removerInicio();
        else {
            Pedido atual = cabeca;
            for (int i = 0; i < k - 1; i++)
                atual = atual.proximo;
            atual.proximo = atual.proximo.proximo;
            tamanho--;
        }
    }

    // Buscar por id_pedido
    public Pedido buscarPorId(int id) {
        Pedido atual = cabeca;
        while (atual != null) {
            if (atual.id_pedido == id) return atual;
            atual = atual.proximo;
        }
        return null;
    }

    //  Buscar por posição
    public Pedido buscarPorPosicao(int pos) {
        if (pos < 0 || pos >= tamanho) return null;
        Pedido atual = cabeca;
        for (int i = 0; i < pos; i++)
            atual = atual.proximo;
        return atual;
    }

    //  Imprimir a lista de pedidos
    public void imprimirLista() {
        if (estaVazia()) {
            System.out.println("Nenhum pedido na fila.");
            return;
        }
        Pedido atual = cabeca;
        System.out.println("\n=== Lista de Pedidos ===");
        int pos = 0;
        while (atual != null) {
            System.out.println(pos + " -> " + atual);
            atual = atual.proximo;
            pos++;
        }
    }

    //  Verifica duplicado (id repetido)
    public boolean existeId(int id) {
        return buscarPorId(id) != null;
    }

    //  Exemplo de uso
    public static void main(String[] args) {
        ListaPedidos lista = new ListaPedidos();

        Pedido p1 = new Pedido(1, "Ana", "X-Burguer", 1, 25.0, "Normal");
        Pedido p2 = new Pedido(2, "Carlos", "Pizza", 2, 50.0, "Urgente");
        Pedido p3 = new Pedido(3, "Maria", "Suco", 3, 9.0, "Prioritario");
        Pedido p4 = new Pedido(4, "João", "Hot Dog", 1, 15.0, "Normal");

        lista.inserirNormal(p1);
        lista.inserirUrgente(p2);
        lista.inserirPrioritario(p3);
        lista.inserirNormal(p4);

        lista.imprimirLista();

        System.out.println("\nRemovendo início (pedido atendido)...");
        lista.removerInicio();
        lista.imprimirLista();

        System.out.println("\nBuscando pedido com id 3:");
        System.out.println(lista.buscarPorId(3));

        System.out.println("\nRemovendo posição 1 (cancelamento aleatório)...");
        lista.removerPosicao(1);
        lista.imprimirLista();
    }
}
