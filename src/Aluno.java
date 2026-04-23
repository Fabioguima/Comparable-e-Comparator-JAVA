// Classe que representa um aluno e permite ordenação por nota
public class Aluno implements Comparable<Aluno> {
    private String nome;
    private int idade;
    private double notaFinal;

    // Construtor -> usado para criar objetos Aluno
    public Aluno(String nome, int idade, double notaFinal) {
        this.nome = nome;
        this.idade = idade;
        this.notaFinal = notaFinal;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    // Comparable -> ordenar por notaFinal
    @Override
    public int compareTo(Aluno outro) {
        return Double.compare(outro.notaFinal, this.notaFinal); // decrescente
    }

     // Define como o objeto será exibido ao imprimir
    @Override
    public String toString() {
        return nome + " | Idade: " + idade + " | Nota: " + notaFinal;
    }
}