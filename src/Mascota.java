public class Mascota {

    private String nombre;
    private String especie;
    private int edad;

    // Constructor
    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Mascota{" + nombre + " (" + especie + ")}";
    }

}
