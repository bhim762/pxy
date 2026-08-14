import java.util.Scanner;
public class demo1 {
    // write a program and print the pattern
    public static void main(String[] args) {
        /*
        write a program and print the percentage in five subject
        */
        double x1=100;//x1 can be math
        double x2=90;// x2 can be hindi
        double x3=60;//x3 can be english
        double x4=100;//x4 can be physics
        double x5=100;//x5 can be chemistry
        double per=(x1+x2+x3+x4+x5)/5;
        System.out.println(per);
        Scanner sc=new Scanner(System.in);
        /*write a program and print  the pattern
        *
        * *
        * * *
        * * * *
        * * * * *
        * * * * * *
        */
        System.out.println("Enter a number");
        int x=sc.nextInt();
        System.out.println("enter second number");
        int y= sc.nextInt();
        for (int s=1;s<=x; s++){
            for (int t=1; t<=s; t++){
                System.out.print("*");
            }
            System.out.println( );
        }
        /* write aa program and  print the pattern
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5
         */
        System.out.println("Enter a number");
        int a=sc.nextInt();
        System.out.println("Enter second number");
        int b=sc.nextInt();
        for (int p=1; p<=a; p++){
            for (int q=1; q<=p; q++){
                System.out.print(q);
            }
            System.out.println( );
        }
        System.out.println("Enter a number");
        int n= sc.nextInt();
        System.out.println("enter second number");
        int m= sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=m; j++){
                System.out.print("*");
            }
            System.out.println( );
        }
       // System.out.println( );
    }
}
