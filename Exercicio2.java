import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inicio, fim, contador;

        System.out.print("Inicio do intervalo ---> " );
        inicio  = sc.nextInt();
        System.out.print("Final do intervalo ---> " );
        fim  = sc.nextInt();

        contador = inicio;
        while(contador <= fim ){
            contador = contador+ 1;
            System.out.println(contador + "");
        }

    }
}
