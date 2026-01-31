package asociacionclases;

public class Cliente {

    private String nombre;
    private Direccion direccion; // Asociación

    public Cliente(String nombre, Direccion direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion.getDireccion());
    }
}


