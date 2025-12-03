public class App {
    public static void main(String[] args) throws Exception {
        //ejercicio 1
        //pide 10 numeros y lso lee en orden invero
        System.out.println("--------------");
        System.out.println("EJERCICIO 3");
        System.out.println("--------------");
        int [] num; //creo el array
        num =new int [10]; //lo defino para 10 espacios

        System.out.println("Por favor intorduzca 10 números");
        for(int i =0; i<10; i++){
        num [i] = Integer.parseInt(System.console().readLine());
        }//cierro for
        System.out.println("Ahora imprimiré sus números en orden inverso");
        for(int k=10; k>0; k--){
            System.out.println(num[(k-1)]);
        }//cierro for
        //asigno valores para numero



        
    }
}
