public class multipleof7{
    public static void main(String[] args){
        int num=78;
        if(num%7==0 && num%5!=0){
            System.out.println("The number is a multiple of 7 and not a multiple of 5.");
        }
        else{
            System.out.println("The number is not a multiple of 7 or is a multiple of 5.");
        }
    }
}