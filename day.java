// public class day{
//     public static void main(String[] args){
//         int day=3;
//         switch(day){
//             case 1:
//             System.out.println("monday");
//             break;
//             case 2:
//             System.out.println("tuesday");
//             break;
//             case 3:
//             System.out.println("wednesday");
//             break;
//             case 4:
//             System.out.println("thursday");
//             break;
//             case 5:
//             System.out.println("friday");
//             break;
//             case 6:
//             System.out.println("saturday");
//             break;
//             case 7:
//             System.out.println("sunday");
//              break;
//              default:
//              System.out.println("invalid day");
//         }
//     }
// }

// public class day{
//     public static void main(String[] args){
//         for(char ch='a';ch<='z';ch++){
//             System.out.println(ch);
//         }

//     }
// }

public class day{
    public static void main(String[] args){
        int n=736367;
        int sum=0;
        while(n>0){
            int d=n%10;
            sum+=d;
            n=n/10;
        }
        System.out.println("the sum of the digits is " +sum);
    }
}