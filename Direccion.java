package asociacionclases;

public class Direccion {

    private String calle;
    private String ciudad;

    public Direccion(String calle, String ciudad) {
        this.calle = calle;
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return calle + ", " + ciudad;
    }
}
