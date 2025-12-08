public class ejercicio_6 {
    public static void main(String[] args) throws Exception {
        //ejercicio 6
        //programa que lea 12 numeros en 1 array; rota elementos
        //de manera que el 0 pase al 1, el 1 al 2 y así; ultima posición al 0
        //luego mostrar

        int[] numero;
        numero= new int[12];
        for(int i =0; i<12; i++){
        System.out.println("Por favor introduzca el valor para el número "+ (i+1)+ ".");
        numero[i] = Integer.parseInt(System.console().readLine());
        }//cierro for

        //hacemos q cambien de posición
        int[] cambio;
        cambio = new int [12];
        cambio[0]= numero [11];
        for(int ii=1; ii<12; ii++){
            cambio [ii] = numero[ii-1];
        }//cierro for

        //bucle para imprimir
        for(int k=0; k<12; k++){
            System.out.print("|"+ numero[k]+"|");
        }//cierro for
        System.out.println();
        System.out.print("----------------------------------------");
        System.out.println();
        for(int k=0; k<12; k++){
            System.out.print("|"+ cambio[k]+"|");
        }//cierro for     
    }//cierro public
}//cierro class