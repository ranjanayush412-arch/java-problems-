import java.util.Scanner;
public class detectInt{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value");
        boolean value=sc.hasNextInt();
        System.out.println(value);
         
    }
}