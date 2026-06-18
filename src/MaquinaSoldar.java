public class MaquinaSoldar {

    private String marca;
    private String modelo;
    private int potencia;
    private String[] metalesPermitidos;

    // Constructor
    public MaquinaSoldar(String marca, String modelo, int potencia, String[] metalesPermitidos) {
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
        this.metalesPermitidos = metalesPermitidos;
    }

    // Método de la propia máquina para soldar usando equalsIgnoreCase
    public void soldar(String metal) {
        boolean puedeSoldar = false;

        // Recorremos el arreglo para ver si el metal es compatible
        for (int i = 0; i < metalesPermitidos.length; i++) {
            if (metalesPermitidos[i].equalsIgnoreCase(metal)) {
                puedeSoldar = true;
                break;
            }
        }

        if (puedeSoldar) {
            System.out.println("La máquina de soldar " + marca + " " + modelo + " solda el " + metal + "."); // [cite: 26]
        } else {
            System.out.println("La máquina de soldar " + marca + " " + modelo + " no puede soldar " + metal + "."); // [cite: 26]
        }
    }

}
