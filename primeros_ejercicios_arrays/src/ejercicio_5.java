public class ejercicio_5 {
    public static void main(String[] args) throws Exception {
        System.out.println("--------------");
        System.out.println("EJERCICIO 5");
        System.out.println("--------------");
        // debo definir 8 valores y señale cual es el más alto y cuál es el menor
        int[] minipekka;
        minipekka = new int[8];
        System.out.println("Por favor intorozuca 8 números:");
        for (int i = 0; i < 8; i++) {
            minipekka[i] = Integer.parseInt(System.console().readLine());
        } // cierro for

        System.out.println("--------");

        // busco el mayor y el menor
        int mayor = minipekka[0];
        int menor = minipekka[0];

        for (int k = 0; k < 8; k++) {
            if (minipekka[k] > mayor) {
                mayor = minipekka[k];
            } // cierro if
            if (minipekka[k] < menor) {
                menor = minipekka[k];
            } // cierro if
        } // cierro for

        // creo el bucle para imprimir
        int f = 0;
        while (f < 8) {
            System.out.print(minipekka[f]);
            if (minipekka[f] == mayor) {
                System.out.print(" --> ES MAYOR");
            } // cierro if mayor
            if (minipekka[f] == menor) {
                System.out.print(" --> es menor");
            } // cierro if menor
            System.out.println();
            f++;
        } // cierrp while

    }// cierro class
}