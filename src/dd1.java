import  java.util.Scanner;
public class dd1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a  number");
        int  x2=sc.nextInt();
        System.out.println("Enter second number");
        int x1= sc.radix();
        int sum=x2+x1;
        System.out.println("Som  of two number is="+sum);
        System.out.println("Enter a String is=");
        String str=sc.nextLine();
        System.out.println("The length  of  string is ="+str.length());
        System.out.println("Enter first number");
        int first=sc.nextInt();
        System.out.println("Enter second number");
        int second =sc.nextInt();
        if (first>second){
            System.out.println("first number is greater then second number is ="+first);
        }
        else
        {
            System.out.println("second number is greater then first number is ="+second);
        }
        System.out.println("enter a number");
        int s=sc.nextInt();
        System.out.println("Enter second number");
        int s1= sc.nextInt();
        int sum1=s+s1;
        System.out.println("sum of two number is ="+sum1);
        System.out.println("enter a number");
        int q=sc.nextInt();
        int x=0;
        for (int i=2; i<q; i++){
            if (q%i==0){
                q=0;
                break;
            }
            else {
                q=1;
            }
        }
        if (q==1){
            System.out.println("prime number is a"+q);
        }
        else {
            System.out.println("prime number is not a"+q);
        }
        System.out.println("Enter a number");
        int a1= sc.nextInt();
        System.out.println("Enter b number");
        int b1=sc.nextInt();
        // without  using extra variable
//        a1=a1+b1;
//        b1=a1-b1;
//    a1=a1-b1;
//        // using extra variable
//        int temp;
//        temp=a1;
//        a1=b1;
//        b1=temp;
        System.out.println(" value ofter Swapping a1 number is ="+a1);
        System.out.println("value ofter swapping  b1 number is ="+b1);
        System.out.println("enter a number");
        int p=sc.nextInt();
        int a=0;
        int b=0;
        int c=1;
        for (int i=1; i<=p; i++){
            a=b;
            b=c;
            c=a+b;
            System.out.println(" "+a);
        }
        System.out.println("Enter a number");
        int n=sc.nextInt();
        if (n%2==0){
            System.out.println("It is a  even number");
        }
        if (n%2!=0){
            System.out.println("It is odd number");
        }

    }
}
