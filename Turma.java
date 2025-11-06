public class Turma {

    private Aluno[] alunos = new Aluno[5];
    private int quantidade = 0;

    public void adicionarAluno(Aluno aluno) {
        if (quantidade < 5) {
            alunos[quantidade] = aluno;
            quantidade++;
        } else {
            System.out.println("Turma cheia!");
        }
    }

    public void listarAlunos() {
        for (Aluno aluno : alunos) {
            aluno.exibirInfo();
        }
    }

    public Aluno buscarPorMatricula(String matricula) {
        Aluno pessoa = null;
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula() == matricula) {
                pessoa = aluno;
            }
        }
        return (pessoa != null) ? pessoa : null;
    }
}