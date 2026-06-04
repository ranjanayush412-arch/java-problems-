/*1.question:-

import java.util.*;
public class ct2 {
    public static void main(String[] args) {
  Scanner sc=new Scanner(System.in);
  String billType=sc.nextLine();
  int unit=sc.nextInt();
  bill b;
  if(billType.equals("ElectricityBill")){
    b=new ElectricityBill(unit);
  }else {
    b=new WaterBill(unit);
  }
  System.out.println(b.calculateAmount());
    }
}
class bill{
    int  calculateAmount(){
        return 0;
    }
}
class ElectricityBill extends bill{
    int unit;
    ElectricityBill(int unit){
        this.unit=unit;
    }
    int calculateAmount(){
        return unit*5;
    }
}
class WaterBill extends bill{
    int unit;
    WaterBill(int unit){
        this.unit=unit;
    }
    int calculateAmount(){
        return unit*2;
    }
}*/
 /*2.question:-
import java.util.*;
public class ct2{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String TeacherName=sc.nextLine();
    String TeacherEmployeeId=sc.nextLine();

    String ClerkName=sc.nextLine();
    String ClerkEmployeeId=sc.nextLine();
    teacher t=new teacher(TeacherName,TeacherEmployeeId);
    System.out.println("Teacher Details:");
    t.display();
    clerk k=new clerk(ClerkName,ClerkEmployeeId);
    System.out.println("Clerk Details:");
    k.display();
    }
}
class Employee{
    String name;
    String EmployeeId;
    Employee(String name,String EmployeeId){
        this.name=name;
        this.EmployeeId=EmployeeId;
    }
    void display(){
        System.out.println("Name:" + name);
        System.out.println("Employee ID:" + EmployeeId);
    }
}
class teacher extends Employee{
    teacher(String name, String EmployeeId){
    super(name,EmployeeId);
    }
}
class clerk extends Employee{
    clerk(String name, String EmployeeId){
    super(name,EmployeeId);
    }
}*/
//3.question:-longest word in a string
/*import java.util.*;
public class ct2 {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String longestWord="";
    String [] words=s.split("\\s+");
    for(String word:words){
    if(word.length()>longestWord.length()){
        longestWord=word;
    }
    }
    System.out.println("Longest Word: " + longestWord);
    }
}
*/
//4.question:-highest total section
/*import java.util.*;
public class ct2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int maxsum=Integer.MIN_VALUE;
        int maxrow=-1;
        int [][] arr=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<r;i++){
            int sum=0;
            for(int j=0;j<c;j++){
                sum+=arr[i][j];
            }
             System.out.println("section"+(i+1)+":"+sum);
            if(sum>maxsum){
                maxsum=sum;
                maxrow=i;
            }
        }
        System.out.println("Highest total section :"+(maxrow+1));
    }
}
*/
//5.question:-game character attack
/*
import java.util.*;
public class ct2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        while(n-->0){
            String type=sc.nextLine();
            gameCharacter gc;
            if(type.equals("warrior")){
                gc=new warrior();
            }
            else if(type.equals("archer")){
                gc=new archer();
            }else{
                gc=new mage();
            }
            System.out.println(gc.attack());
        }
    }
    }
    class gameCharacter{
        String attack(){
        return "";
        }
    }
    class warrior extends gameCharacter{
     String attack(){
        return "warrior attack with the sword!";
    }
    }
    class archer extends gameCharacter{
         String attack(){
            return "archer shoot an arrow";
        }
    }
    
    class mage extends gameCharacter{
          String attack(){
            return "mage cast a spell";
        }
        }
        */
// 6.question:-bank account
/*
       import java.util.*;
       public class ct2{
        public static void main(String [] args){
            Scanner sc=new Scanner(System.in);
            String Accountholder=sc.nextLine();
            int balance=sc.nextInt();
            int intrestamount=sc.nextInt();
            SavingAccount sa=new SavingAccount(Accountholder,balance,intrestamount);
                System.out.println("Account holder:"+sa.Accountholder);
                System.out.println("Final balance:"+ sa.finalAmount());
            

    
        }
       }

       class Account{
        int balance;
        String Accountholder;
        Account(int balance,String Accountholder){
             this.Accountholder=Accountholder;
            this.balance=balance;
        }
       }
       class SavingAccount extends Account{
        int intrestamount;
        SavingAccount(String Accountholder,int balance,int intrestamount){
            super(balance,Accountholder);
            this.intrestamount=intrestamount;
        }
        int finalAmount(){
            return balance+intrestamount;
        }
       }
         */
        //7.question:-remove duplicate character from a string
        /*
        import java.util.*;
        public class ct2 {
            public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
                String s=sc.nextLine();
                String ans="";
                for(int i=0;i<s.length();i++){
                    char ch=s.charAt(i);
                    if(ans.indexOf(ch)==-1){
                        ans+=ch;
                    }
                }
                System.out.println(ans);
            }
        }
        */
       import java.util.*;
public class ct2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int month=sc.nextInt();
        int highest=0;
        int lowest=0;
        int total=0;
            int [] arr=new int[month];
            for(int i=0;i<month;i++){
                arr[i]=sc.nextInt();
                total+=arr[i];
            }
            Arrays.sort(arr);
            highest+=arr[arr.length-1];
            lowest+=arr[0];
        
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.println("Total: " + total);
    }
}