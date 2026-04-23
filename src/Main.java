import java.util.*;  // Importa utilitários como List, ArrayList, Collections

public class Main {
    public static void main(String[] args) {

        // Cria uma lista para armazenar objetos do tipo Aluno
        List<Aluno> alunos = new ArrayList<>();

        // Inserindo 10 alunos
        alunos.add(new Aluno("Vitória Campos da Rosa", 20, 7.5));
        alunos.add(new Aluno("Pedro Costamilan Souza", 19, 9.0));
        alunos.add(new Aluno("Miguel Lobato Corcione", 22, 6.8));
        alunos.add(new Aluno("Kauã Castanho Theobaldo", 21, 8.2));
        alunos.add(new Aluno("Julia Helm Rocha Ferreira", 23, 5.9));
        alunos.add(new Aluno("João Pedro Villa Hernandez", 20, 9.5));
        alunos.add(new Aluno("Gustavo de Souza Scotta", 18, 7.0));
        alunos.add(new Aluno("Gisele Macedo Hijazin", 19, 8.7));
        alunos.add(new Aluno("Fábio Roberto Guimarães Mielczarski", 21, 6.5));
        alunos.add(new Aluno("Lucas Andrade Silva", 22, 9.3)); // nome extra

        //Ordenar por nota (Comparable)
        Collections.sort(alunos);
        System.out.println("Ordenado por nota:");
        for (Aluno a : alunos) {
        System.out.printf("%-35s | Idade: %2d | Nota: %.1f%n",
            a.getNome(), a.getIdade(), a.getNotaFinal());
        }

        //Ordenar por nome
        alunos.sort(new ComparatorNome());
        System.out.println("\nOrdenado por nome:");
        for (Aluno a : alunos) {
        System.out.printf("%-35s | Idade: %2d | Nota: %.1f%n",
            a.getNome(), a.getIdade(), a.getNotaFinal());
        }

        //Ordenar por idade
        alunos.sort(new ComparatorIdade());
        System.out.println("\nOrdenado por idade:");
        for (Aluno a : alunos) {
        System.out.printf("%-35s | Idade: %2d | Nota: %.1f%n",
            a.getNome(), a.getIdade(), a.getNotaFinal());
        }
    }
}