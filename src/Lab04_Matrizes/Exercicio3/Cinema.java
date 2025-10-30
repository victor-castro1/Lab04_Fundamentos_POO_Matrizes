package Lab04_Matrizes.Exercicio3;

public class Cinema {
    private String nomeCinema;
    private boolean[][] assentos;

    public Cinema() {
        this.nomeCinema = "Cinema Desconhecido";
        this.assentos = new boolean[5][5];
    }

    public Cinema(String nomeCinema, boolean[][] assentos) {
        this.nomeCinema = nomeCinema;
        this.assentos = assentos;
    }

    public void imprimirAssentos() {
        System.out.println("Cinema:" + nomeCinema);
        System.out.println();

        System.out.print("| Fileira │ ");
        for (int j = 0; j < assentos[0].length; j++) {
            System.out.print("A" + (j + 1) + " ");
        }
        System.out.println("|");
        System.out.println("|=========|=============================|");

        for (int i = 0; i < assentos.length; i++) {
            System.out.print("|    " + (i + 1) + "    | ");
            for (int j = 0; j < assentos[i].length; j++) {
                if (assentos[i][j]) {
                    System.out.print("🔴 ");
                } else {
                    System.out.print("🟢 ");
                }
            }
            System.out.println("|");
        }

        System.out.println("|========================================|");
        System.out.println("Legenda: 🟢 Livre | 🔴 Ocupado\n");
    }

    public boolean verificarLotacaoFileira(int numeroFileira, int limiteOcupacao) {
        // Verifica se o número da fileira é válido
        if (numeroFileira < 1 || numeroFileira > assentos.length) {
            System.out.println("Erro: Fileira inválida!");
            return false;
        }

        // Conta quantos assentos estão ocupados na fileira
        int assentosOcupados = 0;
        int indiceFileira = numeroFileira - 1; // Ajusta para índice da matriz (0-based)

        for (int j = 0; j < assentos[indiceFileira].length; j++) {
            if (assentos[indiceFileira][j]) {
                assentosOcupados++;
            }
        }

        return assentosOcupados > limiteOcupacao;
    }

    public String getNomeCinema() {
        return nomeCinema;
    }

    public void setNomeCinema(String nomeCinema) {
        this.nomeCinema = nomeCinema;
    }

    public boolean[][] getAssentos() {
        return assentos;
    }

    public void setAssentos(boolean[][] assentos) {
        this.assentos = assentos;
    }
}
