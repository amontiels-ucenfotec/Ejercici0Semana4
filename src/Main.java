//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {// 1. Construir dos Personas
        Persona persona1 = new Persona("Romario", "Salas Cerdas");
        Persona persona2 = new Persona("Carlos", "Pérez");

        // 2. Dar pasaportes con distinto estado
        persona1.sacarPasaporte("12345", "Costarricense", "01/01/2020", "01/01/2030", true); // Vigente
        persona2.sacarPasaporte("67890", "Costarricense", "01/01/2010", "01/01/2020", false); // No vigente

        // Pruebas de vuelo (distinto resultado) [cite: 28]
        System.out.println("--- PRUEBAS DE VUELO ---");
        persona1.tomarVuelo("España");
        persona2.tomarVuelo("México");

        // 3. Constru una Mascota
        Mascota firulais = new Mascota("Firulais", "Perro", 3);

        // Ambas personas tienen la misma Mascota [cite: 28]
        System.out.println("\n--- PRUEBAS DE MASCOTA ---");
        persona1.adoptarMascota(firulais);
        persona2.adoptarMascota(firulais);

        persona1.jugar();
        persona2.jugar();

        // 4 Constru una MaquinaSoldar
        String[] metales = {"hierro", "acero"};
        MaquinaSoldar maquina = new MaquinaSoldar("Miller Electric", "ME123X", 1500, metales);

        // Una persona intenta soldar dos veces, con distinto resultado [cite: 28]
        System.out.println("\n--- PRUEBAS DE SOLDADURA ---");
        persona1.soldar(maquina, "hierro");  // Debería ser exitoso
        persona1.soldar(maquina, "titanio"); // Debería fallar
    }
}