package Lab04_Matrizes.Principal;

import Lab04_Matrizes.Exercicio4.MatrizNumerica;

public class Principal_Exercicio4 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("# Exercício4 - S/ parâmetros");
        MatrizNumerica matriz1 = new MatrizNumerica();
        matriz1.imprimirMatriz();
        Thread.sleep(2000);


        System.out.println("# Exercício4 - C/ parâmetros");
        int[][] numeros1 = {
                {5, 2, 8},
                {1, 10, 3},
                {4, 6, 15}
        };

        MatrizNumerica matriz2 = new MatrizNumerica("Matriz A", numeros1);
        matriz2.imprimirMatriz();
        Thread.sleep(2000);


        System.out.println("# Exercício4 - Verificar Diagonal Principal:");
        System.out.println("Todos os valores da diagonal > 4? " + matriz2.verificarDiagonal(4));
        System.out.println("Todos os valores da diagonal > 5? " + matriz2.verificarDiagonal(5));
        System.out.println("Todos os valores da diagonal > 10? " + matriz2.verificarDiagonal(10));

    }
}
