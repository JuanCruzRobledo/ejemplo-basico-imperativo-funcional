import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("Ana", "Pedro", "Alberto", "Juan");

        //Version imperativa
        List<String> resultado = new ArrayList<>();
        for (String nombre : nombres) {
            if (nombre.startsWith("A")) {
                resultado.add(nombre);
            }
        }

        Collections.sort(resultado);

        for (String nombre : resultado) {
            System.out.println(nombre);
        }

        // Versión funcional
        nombres.stream()
                .filter(n -> n.startsWith("A"))
                .sorted()
                .forEach(System.out::println);
    }
}
