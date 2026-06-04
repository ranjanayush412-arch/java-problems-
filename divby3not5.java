public class divby3not5 {
    public static void main(String[] args){
        int num=80;
        if(num%3==0 && num%5!=0){
            System.out.println("divisible by 3 and not divisible by 5");
        }
        else{
            System.out.println("not divisible by 3 or divisible by 5");
        }
    }
}