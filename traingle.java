public class traingle {
    public static void main(String[] args){
        int a=3;
        int b=4;
        int c=5;
        if(a+b>c && a+c>b && b+c>a){
            System.out.println("valid traingle");
        }else{
            System.out.println("invalid traingle");
        }
    }
}