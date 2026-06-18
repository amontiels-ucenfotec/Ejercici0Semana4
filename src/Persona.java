public class Persona {
    private String nombre;
    private String apellidos;
    private Pasaporte pasaporte;
    private Mascota mascota;

    // Constructor
    public Persona(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public void sacarPasaporte(String numero, String nacionalidad, String emision, String vencimiento, boolean vigente) {
        this.pasaporte = new Pasaporte(numero, nacionalidad, emision, vencimiento, vigente);
    }

    public void tomarVuelo(String pais) {
        if (this.pasaporte != null && this.pasaporte.isEstaVigente()) {
            System.out.println(this.nombre + " " + this.apellidos + " toma un vuelo a " + pais + ".");
        } else {
            System.out.println(this.nombre + " " + this.apellidos + " no puede tomar el vuelo, ya que su pasaporte no está vigente.");
        }
    }

    public void adoptarMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public void jugar() {
        if (this.mascota != null) {
            System.out.println(this.nombre + " está jugando muy feliz con su mascota " + this.mascota.getNombre() + ".");
        } else {
            System.out.println(this.nombre + " no tiene mascota para jugar.");
        }
    }

    public void soldar(MaquinaSoldar maquina, String metal) {
        System.out.print(this.nombre + " intenta soldar: ");
        maquina.soldar(metal);
    }
}