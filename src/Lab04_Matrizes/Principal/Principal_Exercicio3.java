package Lab04_Matrizes.Principal;
import Lab04_Matrizes.Exercicio3.Cinema;

public class Principal_Exercicio3 {
    public static void main (String[] args) throws InterruptedException {
        System.out.println("# Exercício3 - S/ parâmetros");
        Cinema cinema1 = new Cinema();
        cinema1.imprimirAssentos();
        Thread.sleep(2000);


        System.out.println("# Exercício3 - C/ parâmetros");
        boolean[][] assentosPersonalizados = {
                {true, true, false, true, false},
                {true, true, true, true, true},
                {false, false, false, false, false},
                {true, false, true, false, true},
                {false, true, false, true, false}
        };

        Cinema cinema2 = new Cinema("Cinépolis Premium", assentosPersonalizados);
        cinema2.imprimirAssentos();
        Thread.sleep(2000);


        System.out.println("# Exercício3 - verificar lotacao Fileira");
        System.out.println("Fileira 2 tem mais de 3 assentos ocupados? " + cinema2.verificarLotacaoFileira(2, 3));
        System.out.println("Fileira 3 tem mais de 0 assentos ocupados? " + cinema2.verificarLotacaoFileira(3, 0));
    }
}
