import java.util.Comparator;

// Classe que define como comparar objetos do tipo Aluno pela idade
public class ComparatorIdade implements Comparator<Aluno> {

    // Método obrigatório da interface Comparator
    @Override
    public int compare(Aluno a1, Aluno a2) {
        return Integer.compare(a1.getIdade(), a2.getIdade());
    }
}