import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        // Lista de pessoas (nome - sexo)
        List<String> pessoas = Arrays.asList(
                "Ana-Feminino",
                "Carlos-Masculino",
                "Julia-Feminino",
                "Pedro-Masculino",
                "Mariana-Feminino"
        );

        List<String> mulheres = pessoas.stream()
                .filter(pessoa -> pessoa.toLowerCase().contains("feminino"))
                .collect(Collectors.toList());

        mulheres.forEach(System.out::println);
    }
}
