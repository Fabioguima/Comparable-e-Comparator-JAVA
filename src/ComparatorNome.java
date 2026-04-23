import java.util.Comparator;

// Classe que define como comparar objetos do tipo Aluno pelo nome
public class ComparatorNome implements Comparator<Aluno> {

    // Método obrigatório da interface Comparator
    @Override
    public int compare(Aluno a1, Aluno a2) {
        return a1.getNome().compareTo(a2.getNome());
    }
}