import java.util.Scanner;
class Swap{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("enter a : ");
int a= sc.nextInt();
System.out.println("enter b : ");
int b= sc.nextInt();
a=a+b;
b=a-b;
a=a-b;
System.out.println("a = " + a);
System.out.println("b = " + b);
System.out.println("successfully completed");
}
}