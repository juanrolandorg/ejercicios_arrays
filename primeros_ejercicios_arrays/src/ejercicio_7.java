
public class ejercicio_7 {
    public static void main(String[] args) throws Exception {
        int numero[];
        numero = new int[100];
        //imprimo
        for (int i = 0; i < 100; i++) {
            numero[i] = (int) (Math.random() * 21);
        } // cierro for

        for (int i = 0; i < 25; i++) {
            System.out.print(numero[i] + " ");
        } // cierrro for
        System.out.println();

        for (int i = 25; i < 50; i++) {
            System.out.print(numero[i] + " ");
        } // cierrro for
        System.out.println();

        for (int i = 50; i < 75; i++) {
            System.out.print(numero[i] + " ");
        } // cierrro for
        System.out.println();

        for (int i = 75; i < 100; i++) {
            System.out.print(numero[i] + " ");
        } // cierrro for
        System.out.println();
        // necesito pedir que número se a a cambiar
        System.out.print("¿Que numero desea cambiar? ");
        int aCambiatr = Integer.parseInt(System.console().readLine());
        System.out.println();
        System.out.print("Lo desea sustituir por: ");
        int sustituto = Integer.parseInt(System.console().readLine());
        //cmabio valores
        for (int i = 0; i < 100; i++) {
            if (numero[i] == aCambiatr) {
                numero[i] = sustituto;
            } // cierro if
        } // cierro for

        //imprimo
        for (int i = 0; i < 25; i++) {
            if(numero[i]==sustituto){
                System.out.print("'"+ numero[i]+"' ");
            } else {
                System.out.print(numero[i] + " ");
            }
        } // cierrro for
        System.out.println();
        for (int i = 25; i < 50; i++) {
            if(numero[i]==sustituto){
                System.out.print("'"+ numero[i]+"' ");
            } else {
                System.out.print(numero[i] + " ");
            }
        } // cierrro for
        System.out.println();
         for (int i = 50; i < 75; i++) {
            if(numero[i]==sustituto){
                System.out.print("'"+ numero[i]+"' ");
            } else {
                System.out.print(numero[i] + " ");
            }
        } // cierrro for
        System.out.println();
         for (int i = 75; i < 100; i++) {
            if(numero[i]==sustituto){
                System.out.print("'"+ numero[i]+"' ");
            } else {
                System.out.print(numero[i] + " ");
            }
        } // cierrro for
        System.out.println();
    }// cierro public
}// cierro class
