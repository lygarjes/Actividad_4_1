package asociacionclases;

public class Asociacionclases {

    public static void main(String[] args) {

        Direccion dir = new Direccion("Av. Central 123", "Lima");
        Cliente cliente = new Cliente("Juan Pérez", dir);

        cliente.mostrarDatos();
    }
}

