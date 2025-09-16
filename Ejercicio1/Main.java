package Ejercicio1;


public class Main {
    public static void main(String[] args) {

        Vehiculo miCoche = new Vehiculo("Toyota", 180.4);
        Vehiculo miCoche2 = new Coche ("Honda", 200, 5);
        miCoche.mostrarInformacion();
        miCoche2.mostrarInformacion();

    }
}

