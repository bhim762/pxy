import java.util.Scanner;
public class concatetionOfTwoString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a  String");
        String str1=sc.nextLine();
        System.out.println("enter Second String");
        String str2= sc.nextLine();
        String con=str1+str2;
        System.out.println("Concatetion of two String is "+con);
    }

}
