
// Hélio Cassimiro de Souza Neto
// Matrícula: 1261940735

import java.util.Scanner;

public class App {
     public static void main(String[] args) throws Exception {
     Scanner scan = new Scanner(System.in);   
 
     System.out.print("Digite um número inteiro: ");
     int numero = scan.nextInt();

     if (numero % 2 == 0) {
        System.out.println("O número " + numero + " é par.");
        
     } else {
        System.out.println("O número " + numero + " é ímpar");

     scan.close();  
     
  }         
 }
}
