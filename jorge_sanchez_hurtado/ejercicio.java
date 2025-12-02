
import java.util.Scanner;

public static void main() {
int num1 = 0;
int num2 = 0;



Scanner scanner = new Scanner(System.in);
System.out.println("Ingrese el primer numero:");
num1 = scanner.nextInt();
System.out.println("Ingrese el segundo numero:");
num2 = scanner.nextInt();

for (int i = num1; i <= num2; i++) {
    if (i % 2 == 0) {
        System.out.println(i + " es par");
    } else {
        System.out.println(i + " es impar");
    }



}