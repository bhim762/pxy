import java.util.Scanner;
public class primeNumberCheck {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // write a program and print the sum of natural number using while number
        System.out.println("Enter a  number");
        int p=sc.nextInt();
        int sum=0;
        int num1=1;
        while (num1<=p){
            sum=sum+num1;
            num1++;
        }
        System.out.println(sum);
        System.out.println("Enter a number");
        int n= sc.nextInt();
        int num=1;
        while (num<=n){
            System.out.println("Natural number is="+num);
            num++;
        }
    }
}
