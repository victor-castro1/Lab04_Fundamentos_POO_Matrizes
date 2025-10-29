package Lab04_Matrizes.Principal;

import Lab04_Matrizes.Exercicio2.EstoqueLoja;

public class Principal_Exercicio2 {
    public static void main (String[] args) throws InterruptedException {
        System.out.println("# Exercício2 - S/ parâmetros ");
        EstoqueLoja estoque1 = new EstoqueLoja();
        estoque1.imprimirEstoque();
        Thread.sleep(2000);


        System.out.println("# Exercício2 - C/ parâmetros ");
        int[][] quantidades = {
                {100, 30},
                {150, 45},
                {80, 60},
                {200, 25}
        };
        EstoqueLoja estoque2 = new EstoqueLoja("Notebook Dell", quantidades);
        estoque2.imprimirEstoque();
        Thread.sleep(2000);


        System.out.println("# Exercício2 - verificar lote Crítico ");
        System.out.println("Algum lote vendeu mais de 50 unidades? " + estoque2.verificarLoteCritico(50));
        System.out.println("Algum lote vendeu mais de 40 unidades? " + estoque2.verificarLoteCritico(40));
        System.out.println("Algum lote vendeu mais de 70 unidades? " + estoque2.verificarLoteCritico(70));

    }
}
