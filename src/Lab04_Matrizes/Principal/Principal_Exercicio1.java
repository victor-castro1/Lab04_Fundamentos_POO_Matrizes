package Lab04_Matrizes.Principal;
import Lab04_Matrizes.Exercicio1.SalaDeAula;

public class Principal_Exercicio1 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println();
        System.out.println("# Exercício1 - S/ parâmetros ");

        SalaDeAula salaA = new SalaDeAula();
        salaA.imprimirInformacoes();
        Thread.sleep(5000);

        System.out.println();
        System.out.println("# Exercicio1 - C/ Parâmetros");

        int[][] notasAlunos = {
                {85, 90, 78},
                {92, 88, 95},
                {70, 75, 80},
                {60, 65, 70},
                {95, 98, 100}
        };

        SalaDeAula salaX = new SalaDeAula("Turma de Flutter Proficiente", notasAlunos);
        salaX.imprimirInformacoes();
        Thread.sleep(5000);

        System.out.println();
        System.out.println("# Exercicio1 - Verificar Notas acima");

        System.out.println("Verificando notas igual ou acima de 60");
        salaX.verificarNotasAcima(60);

        System.out.println("Verificando notas igual ou acima de 70");
        salaX.verificarNotasAcima(70);

        System.out.println("Verificando notas igual ou acima de 80");
        salaX.verificarNotasAcima(680);

    }
}
