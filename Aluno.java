public class Aluno {

    private String nome;
    private String matricula;
    private double nota1;
    private double nota2;

    public Aluno(String nome, String matricula, double nota1, double nota2) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public String situacao() {
        return (calcularMedia() >= 7) ? "Aprovado" : "Reprovado";
    }

    public void exibirInfo() {
        System.out.println("Nome: " + nome + "\nMatricula: " + matricula + "\nNotas: " + nota1 + " | " + nota2
                + "\nMedia: " + calcularMedia() + "\nSituaçao: " + situacao());
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }
}