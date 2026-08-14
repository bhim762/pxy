import java.util.Scanner;
public class EvenOddNumber {
    public static void main(String[] args) {
        //increment decrement operators
        int x=5;
        x--;
        System.out.println(x);
        int y=77;
        System.out.println(y);
        y++;
        System.out.println(y);
        Scanner sc=new Scanner(System.in);
        // write a program and print the percentage in five subject
        System.out.println("Enter Math Marks :");
        float x1= sc.nextFloat();
        System.out.println("Enter Hindi marks:");
        float x2= sc.nextFloat();
        System.out.println("Enter English marks:");
        float x3= sc.nextFloat();
        System.out.println("Enter Physics marks:");
        float x4= sc.nextFloat();
        System.out.println("Enter Chemistry marks:");
        float x5= sc.nextFloat();
        float per=(x1+x2+x3+x4+x5)/5;
        System.out.println("Percentage in five subject:"+per);
        // write  a program and print the divided people into three age
        System.out.println("enter a number");
        int p= sc.nextInt();
        if (p<=12){
            System.out.println("child"+p);
        }
        if (p>12 && p<18){
            System.out.println("Teenager"+p);
        }
        if (p>=18){
            System.out.println("Older"+p);
        }
        System.out.println("Enter a number");
        int n= sc.nextInt();
        if (n%2==0){
            System.out.println("even number is:"+n);
        }
        if (n%2!=0){
            System.out.println("Odd number is:"+n);
        }

    }
}
