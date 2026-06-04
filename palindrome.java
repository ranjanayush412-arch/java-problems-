public class palindrome {
    public static void main(String[] args){
        int num=12321,rev=0,temp=num;
        while(num>0){
            int d=num%10;
            rev=(rev*10)+d;
            num/=10;
        }
        if(temp==rev){
            System.out.println("palindrome number");
        }
        else{
            System.out.println("not a palindrome number");
        }
    }
}