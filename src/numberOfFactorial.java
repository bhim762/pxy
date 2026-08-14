import java.util.Scanner;
public class numberOfFactorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // write a program and print the sum of two number is
        System.out.println("enter a number");
        int s1=sc.nextInt();
        System.out.println("Enter second number is");
        int s2=sc.nextInt();
        int sum1=s1+s2;
        System.out.println("Sum of two number is = "+sum1);
        /*
        write a program and print the pattern
        * * * * * * *
        * * * * * * *
        * * * * * * *
        * * * * * * *
        */
        System.out.println("Enter a number");
        int x1=sc.nextInt();
        System.out.println("Enter sec number ");
        int x2=sc.nextInt();
        for (int l1=0; l1<x1; l1++){
            for(int l2=0; l2<x2; l2++){
                System.out.print("*");
            }
            System.out.println( );
        }
        /* write a program nad print the pattern
        * * * * *
        * * * *
        * * *
        * *
        *
         */
        System.out.println("Enter b number is");
        int b=sc.nextInt();
        for(int p=0;p<b; p++){
            for (int q=0;q<b+1-p; q++){
                System.out.print("*");
            }
            System.out.println( );
        }
        /* write a program and print the pattern
        *
        *  *
        *  *  *
        *  *  *  *
        *  *  *  *  *  */
        System.out.println("Enter a number");
        int a=sc.nextInt();
        for (int i=0; i<a; i++){
            for(int j=0; j<i; j++){
                System.out.print("*");
            }
            System.out.println( );
        }
        System.out.println("Enter first number");
        int first=sc.nextInt();
        System.out.println("Enter second number ");
        int second =sc.nextInt();
        int sum=first+second;
        System.out.println("Sum of two number is = "+sum);
        System.out.println("Enter a number");
        int n= sc.nextInt();
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
//            System.out.println("Number of Factorial is ="+fact);
        }
        System.out.println("Number of Factorial is ="+fact);

    }
}
