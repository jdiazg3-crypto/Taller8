package Ejercicio2;


public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Ana", 20, "A12345");
        Estudiante e2 = new Estudiante("Luis", 22, "B67890");

        System.out.println(" ---Detalles del Estudiante 1 ---");
        e1.mostrarDetalles();

        System.out.println(" ---Detalles del Estudiante 2 ---");
        e2.mostrarDetalles();
    }
}
