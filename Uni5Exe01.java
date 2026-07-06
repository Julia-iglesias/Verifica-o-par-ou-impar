import java.util.Scanner;
public class Uni5Exe01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        for ( int i = 1; i <= 10; i++ ) {
            System.out.println("Digite 10 números para verificar se é par ou ímpar:");
            int num = teclado.nextInt();
            num = num % 2;

            if (num == 0) {
                System.out.println("Par");
                
            } else {
                System.out.println("ímpar");
            }
        }
        teclado.close();
    }

}
