public class Main {
    public static void main(String[] args) {

        Turma sala = new Turma();

        sala.adicionarAluno(null);
        sala.adicionarAluno(null);
        sala.adicionarAluno(null);

        sala.listarAlunos();

        System.out.println(sala.buscarPorMatricula("123"));

    }
}