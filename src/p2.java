import java.util.Scanner ;
public class p2 {
    public static void main(String[] args) {
        /*write  a  program and print the pattern

        * */

        //Scanner sc=new Scanner(System.in);

        System.out.println("Enter a character");

        System.out.println("Enter a number");

        int n= 5;
        for (int i=1; i<=5; i++){
            char ch ='A';
            for (int j=1; j<=i; j++){
                System.out.print(ch);
            }
            System.out.println( );
        }
    }

}
