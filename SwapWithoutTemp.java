import java.util.Scanner;
class SwapWithoutTemp{
public static void main(String []args){
Scanner sc = new Scanner(System.in);

System.out.println("Enter the value of A: ");
int a = sc.nextInt();

System.out.println("Enter the value of B: ");
int b = sc.nextInt();

System.out.println("------------------");
System.out.println("Before Swapping");
System.out.println("------------------");
System.out.println("value of A: " + a);
System.out.println("value of B: " + b);

a = a + b;
b = a - b;
a = a - b;

System.out.println("------------------");
System.out.println("After Swapping");
System.out.println("------------------");
System.out.println("value of A: " + a);
System.out.println("value of B: " + b);
}
}