// import java.util.Scanner;
// public class string{
//     public static void main(String[] args){
//         String name="mohit kumar";
//         System.out.println(name.toLowerCase());
//     }
// } 
//  // problem 1
 
// public class string{
//     public static void main (String[] args){
//         String name=" mohit kumar";
//         System.out.println(name.replace(" " ,"_"));
//     }
// }  
// problem 2
import java.util.Scanner;
public class string{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String name="dear <|name|> thanks a lots";
        System.out.println("Enter your name");
        String ch=sc.nextLine();
        name=name.replace("<|name|>" , "mohit kumar");
        System.out.println(name);
    }
}   
