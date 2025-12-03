public class ejercicio_4 {
    public static void main(String[] args) throws Exception {

        // ejercicio 2, igual pero con símbolos
        System.out.println("--------------");
        System.out.println("EJERCICIO 4");
        System.out.println("--------------");
        // 12 numeros random del 0 al 100;
        // almacenar cuadrado y cubo
        int[] numero;
        numero = new int[12];
        int[] cuadrado;
        cuadrado = new int[12];
        int[] cubo;
        cubo = new int[12];
        // Asignamos valores para numero, y lo aprovechamos para darles valores a cubo y
        // a cuadrado
        System.out.printf("%-10s %-12s %-12s%n", "Numero", "Cuadrado", "Cubo");
        System.out.println("-------------------------------------");

        for (int i = 0; i < 12; i++) {
            numero[i] = (int) (Math.random() * 101);
            cuadrado[i] = numero[i] * numero[i];
            cubo[i] = numero[i] * numero[i] * numero[i];
            System.out.printf("%-10d %-12d %-12d%n", numero[i], cuadrado[i], cubo[i]);
        } // cierro for
    }
}// sierro class
