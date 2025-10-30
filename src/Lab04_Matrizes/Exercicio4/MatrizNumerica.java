package Lab04_Matrizes.Exercicio4;

public class MatrizNumerica {
    private String nomeMatriz;
    private int[][] matrizNumeros;

    public MatrizNumerica() {
        this.nomeMatriz = "Matriz Desconhecida";
        this.matrizNumeros = new int[0][0];
    }

    public MatrizNumerica(String nomeMatriz, int[][] matrizNumeros) {
        this.nomeMatriz = nomeMatriz;
        this.matrizNumeros = matrizNumeros;
    }

    public void imprimirMatriz() {
        System.out.println("Nome da Matriz:" + nomeMatriz);

        int maxDigitos = encontrarMaximoDigitos(); // Ajustar espaçamento

        for (int i = 0; i < matrizNumeros.length; i++) {
            System.out.print(" ");
            for (int j = 0; j < matrizNumeros[i].length; j++) {
                System.out.printf("%" + maxDigitos + "d  ", matrizNumeros[i][j]);
            }
            System.out.println("");
        }
        System.out.println("");
    }
    private int encontrarMaximoDigitos() {
        int max = 0;
        for (int i = 0; i < matrizNumeros.length; i++) {
            for (int j = 0; j < matrizNumeros[i].length; j++) {
                int digitos = String.valueOf(Math.abs(matrizNumeros[i][j])).length();
                if (matrizNumeros[i][j] < 0) digitos++;
                if (digitos > max) max = digitos;
            }
        }
        return Math.max(max, 2);
    }

    public boolean verificarDiagonal(int valorMinimo) {
        if (matrizNumeros.length != matrizNumeros[0].length) {
            System.out.println("Aviso: Matriz não é quadrada!");
            return false;
        }
        for (int i = 0; i < matrizNumeros.length; i++) {
            if (matrizNumeros[i][i] <= valorMinimo) {
                return false;
            }
        }
        return true;
    }

    public String getNomeMatriz() {
        return nomeMatriz;
    }

    public void setNomeMatriz(String nomeMatriz) {
        this.nomeMatriz = nomeMatriz;
    }

    public int[][] getMatrizNumeros() {
        return matrizNumeros;
    }

    public void setMatrizNumeros(int[][] matrizNumeros) {
        this.matrizNumeros = matrizNumeros;
    }
}
