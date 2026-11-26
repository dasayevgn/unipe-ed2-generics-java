import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Exemplo de Upper Bounded Wildcard (? extends Number).
     * Como Pilha<Integer> NÃO é subclasse de Pilha<Number> (invariância),
     * o wildcard permite aceitar pilhas de qualquer subclasse de Number (Integer, Double, etc.).
     * Ideal para LEITURA segura dos elementos.
     */
    public static double somarElementos(Pilha<? extends Number> pilha) {
        double soma = 0.0;
        while (!pilha.estaVazia()) {
            // Sabemos com segurança que todo item é um Number, então podemos chamar doubleValue()
            soma += pilha.desempilhar().doubleValue();
        }
        return soma;
    }

    /**
     * Exemplo de Lower Bounded Wildcard (? super Integer).
     * Aceita listas tipadas com Integer ou suas superclasses (Number, Object).
     * Ideal para INSERÇÃO segura de valores inteiros.
     */
    public static void adicionarNumeros(List<? super Integer> lista) {
        lista.add(10);
        lista.add(20);
        lista.add(30);
    }

    /**
     * Exemplo de Unbounded Wildcard (<?>).
     * Aceita uma pilha de qualquer tipo quando só precisamos de operações genéricas.
     */
    public static void exibirTamanho(Pilha<?> pilha) {
        System.out.println("Tamanho atual da pilha: " + pilha.tamanho());
    }

    public static void main(String[] args) {
        System.out.println("=== 1. TESTE DE REUSO E TYPE SAFETY (Pilha<String>) ===");
        Pilha<String> pilhaDisciplinas = new Pilha<>();
        pilhaDisciplinas.empilhar("Estruturas de Dados 2");
        pilhaDisciplinas.empilhar("Banco de Dados");
        pilhaDisciplinas.empilhar("Programação Orientada a Objetos");

        // DEMONSTRAÇÃO DE TYPE SAFETY (Descomente a linha abaixo durante o vídeo para mostrar o erro de compilação):
        // pilhaDisciplinas.empilhar(100); // Erro em tempo de compilação: Incompatible types!

        exibirTamanho(pilhaDisciplinas);
        System.out.println("Pilha completa: " + pilhaDisciplinas);

        // Retorno já vem tipado como String, sem necessidade de cast (String)
        String removida = pilhaDisciplinas.desempilhar();
        System.out.println("Disciplina desempilhada: " + removida);
        System.out.println("Novo topo: " + pilhaDisciplinas.topo());

        System.out.println("\n=== 2. TESTE DE UPPER BOUNDED WILDCARD (? extends Number) ===");
        Pilha<Integer> pilhaInteiros = new Pilha<>();
        pilhaInteiros.empilhar(10);
        pilhaInteiros.empilhar(20);
        pilhaInteiros.empilhar(30);

        Pilha<Double> pilhaDecimais = new Pilha<>();
        pilhaDecimais.empilhar(5.5);
        pilhaDecimais.empilhar(4.5);

        // O mesmo método somarElementos funciona para Pilha<Integer> e Pilha<Double>
        System.out.println("Soma da Pilha<Integer>: " + somarElementos(pilhaInteiros));
        System.out.println("Soma da Pilha<Double>: " + somarElementos(pilhaDecimais));

        System.out.println("\n=== 3. TESTE DE LOWER BOUNDED WILDCARD (? super Integer) ===");
        List<Number> listaNumeros = new ArrayList<>();
        adicionarNumeros(listaNumeros);
        System.out.println("Lista preenchida via <? super Integer>: " + listaNumeros);
    }
}