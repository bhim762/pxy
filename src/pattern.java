import java.util.Scanner;
public class pattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter row");
        int r= sc.nextInt();
        System.out.println("Enter colum");
        int c= sc.nextInt();
        for (int i=1;i<r;i++){
            for (int j=1;j<=c;j++){
                if (r==1 || i==r ||c==1 ||j==c){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
                System.out.println();
            }
        }
    }
}
