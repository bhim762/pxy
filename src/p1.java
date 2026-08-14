import java.util.Scanner;
public class p1 {


    public static void printFiboonacciSequence( int count){
        int a=0;
        int b=1;
        int c=1;
        for (int i=1; i<=count; i++){
            System.out.println(a+ " ,");
            a=b;
            b=c;
            c=a+b;
        }
    }
    public static void main(String[] args) {
        /* write a program to check if vowel is present in a string */
        System.out.println(p1("Hello"));
        System.out.println(p1("TV"));
        printFiboonacciSequence(10);
        /* write a program ang print the given number is prime number*/
        System.out.println(isPrime(19));// true
        System.out.println(isPrime(49));// false
        /* write a program and print the reverse array */
        int [] arr1={10,20,100,200,300};
        for (int z= arr1.length-1; z>=0; z--){
            System.out.println("Reverse array is : "+arr1[z]);
        }
        Scanner sc=new  Scanner (System.in);
        /* write a program and print the search of element in an array*/
        int [] arr={ 10,20,30,40,50,60};
        int search=60;
        for (int i=1; i<arr.length; i++){
            if(arr[i]==search){
                System.out.println("Found answer" +arr[i]);
            }
        }
        int n=sc.nextInt();
        int numOfDigit = 0;
        int original_n = n;
        while (n>0){
            n=n/10;
            numOfDigit++;
        }
        System.out.println("Count the number of digit :"+n+ "" +numOfDigit);
    }
    public static boolean isPrime(int n){
        if (n==0 || n==1){
            return false;
        }
        if (n==2){
            return true;
        }
        for (int i=2; i<=n/2; i++){
            if (n%i==0){
                return false;
            }
        }
        return true;
    }
    public static boolean p1(String input){
        return input.toLowerCase().matches(" [aeiou]");
    }
}
