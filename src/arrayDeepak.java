import java.text.SimpleDateFormat;
import java.util.Date;

public class arrayDeepak {
    public static void main(String[] args) {
        // write a program and print the prime number check
        String pattern="MM-dd-yyyy";
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat(pattern);
        String date=simpleDateFormat.format(new Date());
        System.out.println(date);

        int [] arr={100,200,300,400,500};
        for(int i=arr.length-1; i>=0; i--){
            System.out.println(arr[i]);
        }
    }
}
