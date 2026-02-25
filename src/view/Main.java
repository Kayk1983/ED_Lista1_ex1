package view;
import java.util.Scanner;
import controller.multi;

public class Main {
 public static void main (String[] args) {
	 
	 Scanner sc = new Scanner(System.in);
	 System.out.println(" escreva o valor de A");
	 int a = sc.nextInt(); 
	 
	 System.out.println(" escreva o valor de B");
	 int b = sc.nextInt();
	 
	 multi controller = new multi();
	 int resultado = controller.multipli(a, b);
	 System.out.println("O resultado da multiplicação é " +resultado);
 }
}
