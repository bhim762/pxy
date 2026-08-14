import java.util.Scanner;
public class vowel {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);/*
        write a java program and print the pattern
        * * * * * * * * * * * *
        * * * * * * * * * * * *
        * * * * * * * * * * * *
        */
        /*
        write a java program and print the pattern
        *
        * *
        * * *
        * * * *
        * * * * *
         */
        System.out.println("Enter a number");
        int x=sc.nextInt();
        for (int p=1; p<=x; p++){
            for(int q=1; q<=p; q++){
                System.out.print("*");
            }
            System.out.println( );
        }
        System.out.println("Enter a number");
        int n=sc.nextInt();
        System.out.println("Enter second number");
        int m=sc.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                System.out.print("*");
            }
            System.out.println( );
        }
        System.out.println("Enter a character");
        char c1=sc.next().charAt(0);
        if((c1>='a'&&c1<='z')||(c1<='A'&&c1<='Z')){
            System.out.println("Alphabet");
        }
        else{
            System.out.println("Not Alphabet");
        }
        System.out.println("Enter a character");
        char c=sc.next().charAt(0);
        if(c=='A'||c=='E'||c=='O'||c=='U'|| c=='I'||c=='a'||c=='e'||c=='o'||c=='i'||c=='u'){
            System.out.println("vowel");
        }
        else if((c>='A'&&c<='Z')||(c>='a'&&c<='z')){
            System.out.println("Constant");
        }
        else{
            System.out.println("Invalid input");
        }

    }
}
