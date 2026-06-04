public class armstrong {
    public static void main(String[] args){
        int num=456, rev=0,sum=0,temp=num;
        while(num>0){
            int d=num%10;
            rev=(rev*10)+d;
            sum=sum+(d*d*d);
            num=num/10;
        }
        if(temp==sum){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}