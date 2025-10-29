package Lab04_Matrizes.Exercicio1;

public class SalaDeAula {
    private String NomeTurma;
    private int[][] notasAlunos;

    public SalaDeAula() {
        NomeTurma = "Turma Desconhecida";
        this.notasAlunos = new int[5][3];
    }

    public SalaDeAula(String nomeTurma, int[][] notasAlunos) {
        NomeTurma = nomeTurma;
        this.notasAlunos = notasAlunos;
    }

    public void imprimirInformacoes() {
        System.out.println("Turma: " + NomeTurma);

        for (int i = 0; i < notasAlunos.length; i++) {
            System.out.print("Aluno " + (i + 1) + ": ");
            for (int j = 0; j < notasAlunos[i].length; j++) {
                System.out.print("Nota " + (j + 1) + " = " + notasAlunos[i][j]);
                if (j < notasAlunos[i].length - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }

    public boolean verificarNotasAcima(int valorMinimo) {
        for (int i = 0; i < notasAlunos.length; i++) {
            for (int j = 0; j < notasAlunos[i].length; j++) {
                if (notasAlunos[i][j] < valorMinimo) {
                    return false;
                }
            }
        }
        return true;
    }

    public String getNomeTurma() {
        return NomeTurma;
    }

    public void setNomeTurma(String nomeTurma) {
        NomeTurma = nomeTurma;
    }

    public int[][] getNotasAlunos() {
        return notasAlunos;
    }

    public void setNotasAlunos(int[][] notasAlunos) {
        this.notasAlunos = notasAlunos;
    }
}
