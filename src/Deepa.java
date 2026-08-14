/* write a java program and print the pattern
1
1 2
1 2 3
1 2 3 4
1 2 3 4 55

* */
import java.util.Scanner;
public class Deepa {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        /* write a program and print the umber of divisible by even number and also divisible by 3*/
        /* write a program and print the pattern
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5
        * */
        System.out.println("Enter a number");
        int a1=sc.nextInt();
        for (int v=1; v<=a1; v++){
            for (int v1=1; v1<=v; v1++){
                System.out.print(v1);
            }
            System.out.println( );
        }
        System.out.println("Enter a number");
        int c=sc.nextInt();
        if(c%2==0){
            System.out.println("Even number"+c);
        } else if (c%3==0) {
            System.out.println("It is divisible by three"+c);

        }
        else {
            System.out.println("it is empty number");
        }
        /* write a java program and print the pattern
        1 2 3 4 5 6
        1 2 3 4 5 6
        1 2 3 4 5 6
        1 2 3 4 5 6
        * */
        System.out.println("Enter first number");
        int fis=sc.nextInt();
        System.out.println("Enter second number");
        int sec =sc.nextInt();
        for (int p=1; p<=fis; p++){
            for (int q=1; q<=sec; q++){
                System.out.print(q);
            }
            System.out.println();
        }
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println( );
        }
    }
}
