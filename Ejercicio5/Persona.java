package Ejercicio5;


public class Persona {
    private String nombre; 

    public Persona(String nombre) {
        this.nombre = nombre;
    }
}
    class Estudiante extends Persona {
    private String matricula;

    public Estudiante(String nombre, String matricula) {
        super(nombre);
        this.matricula = matricula;
    }

    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre); 
        System.out.println("Matrícula: " + matricula);
    }
}
