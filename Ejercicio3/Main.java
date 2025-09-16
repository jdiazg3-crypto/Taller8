package Ejercicio3;

public class Main {
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado("Carlos", 2500.0);
        Gerente gerente1 = new Gerente("Laura", 5000.0, "Recursos Humanos");

        System.out.println(" ---Detalles del Empleado ---");
        empleado1.mostrarDetalles();

        System.out.println(" ---Detalles del Gerente ---");
        gerente1.mostrarDetalles();
    }
}

