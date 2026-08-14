import java.util.Scanner;
public class lengthOfString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // write  a program and print the sum oof  two  number
        System.out.println("enter first number");
        System.out.println("Enter first string");
        String a= sc.nextLine();
        System.out.println("Enter second String");
        String b= sc.nextLine();
        String c=a+b;
        System.out.println("Concatenate of two String of two String is ="+c);
        System.out.println("Enter a String");
        String str=sc.nextLine();
        System.out.println("Length of string is="+str.length());
    }
}
