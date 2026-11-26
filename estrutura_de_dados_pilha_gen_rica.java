import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

/**
 * Implementação de uma estrutura de dados Pilha (LIFO - Last In, First Out)
 * utilizando Generics em Java (<T>).
 *
 * @param <T> O tipo de dado que a pilha irá armazenar.
 */
public class Pilha<T> {

    // Lista interna parametrizada com o tipo genérico T.
    // Isso garante reuso de código sem precisar criar PilhaString, PilhaInteger, etc.
    private final List<T> elementos;

    public Pilha() {
        this.elementos = new ArrayList<>();
    }

    /**
     * Adiciona um elemento no topo da pilha.
     * Garante Type Safety: o compilador impede a inserção de tipos diferentes de T.
     *
     * @param item Elemento do tipo T a ser empilhado.
     */
    public void empilhar(T item) {
        elementos.add(item);
    }

    /**
     * Remove e retorna o elemento do topo da pilha.
     * Como o retorno já é do tipo T, não é necessário fazer cast manual.
     *
     * @return O elemento do topo do tipo T.
     */
    public T desempilhar() {
        if (estaVazia()) {
            throw new EmptyStackException();
        }
        return elementos.remove(elementos.size() - 1);
    }

    /**
     * Consulta o elemento no topo sem removê-lo.
     *
     * @return O elemento no topo da pilha.
     */
    public T topo() {
        if (estaVazia()) {
            throw new EmptyStackException();
        }
        return elementos.get(elementos.size() - 1);
    }

    public boolean estaVazia() {
        return elementos.isEmpty();
    }

    public int tamanho() {
        return elementos.size();
    }

    @Override
    public String toString() {
        return elementos.toString();
    }
}