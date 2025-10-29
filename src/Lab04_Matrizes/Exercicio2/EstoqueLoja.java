package Lab04_Matrizes.Exercicio2;

public class EstoqueLoja {
    private String NomeProduto;
    private int[][] quantidadesPorLote;

    public EstoqueLoja() {
        NomeProduto = "Produto Desconhecido";
        this.quantidadesPorLote = new int[4][2];
    }

    public EstoqueLoja(String nomeProduto, int[][] quantidadesPorLote) {
        NomeProduto = nomeProduto;
        this.quantidadesPorLote = quantidadesPorLote;
    }

    public void imprimirEstoque() {
        System.out.println(NomeProduto);

        for (int i = 0; i < quantidadesPorLote.length; i++) {
            System.out.println("Lote:" + (i + 1));
            System.out.println("Quantidade alocadas:" + quantidadesPorLote[i][0]);
            System.out.println("Quantidade alocadas:" + quantidadesPorLote[i][1]);
        }
    }

    public boolean verificarLoteCritico(int valorLimiteVendas) {
        for (int i = 0; i < quantidadesPorLote.length; i++) {
            if (quantidadesPorLote[i][1] > valorLimiteVendas) {
                return true;
            }
        }
        return false;
    }

    public String getNomeProduto() {
        return NomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        NomeProduto = nomeProduto;
    }

    public int[][] getQuantidadesPorLote() {
        return quantidadesPorLote;
    }

    public void setQuantidadesPorLote(int[][] quantidadesPorLote) {
        this.quantidadesPorLote = quantidadesPorLote;
    }
}



