 import java.util.Scanner;
 public class cbsepercentage {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the marks of subject 1");
        int maths=sc.nextInt();
        System.out.println("enter the marks of subject 2");
        int chemistry=sc.nextInt();
        System.out.println("enter the marks of subject 3");
        int physics=sc.nextInt();
        System.out.println("enter the marks of subject 4");
        int english=sc.nextInt();
        System.out.println("enetr the marks of subject 5");
        int hindi=sc.nextInt();
        int total=maths+chemistry+physics+english+hindi;
        double percentage=(total/500.00)*100;
        System.out.println("the percentage is "+ percentage);
       
    }
}

// import java.util.Scanner;

// public class cbsepercentage {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         float sub1, sub2, sub3, sub4, sub5;
//         float total, percentage;

//         // Taking input
//         System.out.println("Enter marks of 5 subjects:");
//         sub1 = sc.nextFloat();
//         sub2 = sc.nextFloat();
//         sub3 = sc.nextFloat();
//         sub4 = sc.nextFloat();
//         sub5 = sc.nextFloat();

//         // Calculating total and percentage
//         total = sub1 + sub2 + sub3 + sub4 + sub5;
//         percentage = (total / 500) * 100;

//         // Output
//         System.out.println("Total Marks = " + total);
//         System.out.println("Percentage = " + percentage + "%");

//         sc.close();
//     }
// }
