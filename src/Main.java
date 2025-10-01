import java.util.List;

/**
 * Clase principal del Proyecto que muestra el uso de Bucles
 * @author Xochitl Pérez Antonel
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {

        // === Ejemplos de Bucles === //

        //While
        int contador = 1;
        while (contador <= 5){
        System.out.println("Contador: "+ contador);
        contador++; // importante incrementar para evitar bucle infinito
        }

        // Do While
        int numero = 1;
        do{
            System.out.println("Número: " + numero);
            numero++;
        } while (numero <= 5);

        //For clásico
        for (int i = 1; i<= 5; i++){
        System.out.println("Iteración: " + i);
        }

        //for each (enhanced for)
        String[] frutas = {"Manzana", "Banana", "Naranja", "Cereza"};
        for (String fruta : frutas){
        System.out.println("Fruta: " + fruta);
        }

        List<String> nombres = List.of("Ana","Pedro", "Luis", "Maria");

        //For each para listas
        nombres.forEach(System.out::println);
        //For each para listas
        nombres.forEach(n -> System.out.println(n));

        //Stream (Desde Java 8)
        //Stream forEach con lambda
        nombres.stream()
        .forEach(nombre -> System.out.println("Nombre: " + nombre));

        //Stream Filtrar y recorrer
        System.out.println("\nNombre con más de 3 letras: ");
        nombres.stream()
                .filter(n -> n.length() > 3 )
                .forEach(System.out::println);




    }
}