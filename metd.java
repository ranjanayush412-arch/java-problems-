// public class metd{
//     static void logic(int x){
//         for(int i=1;i<=10;i++){
//           int mul=x*i;
//             System.out.printf("%d X %d = %d\n",x,i,mul );
//         }   
//     }
        
//         public static void main(String[] args){
//      logic(9);
//      System.out.printf("\n");
//      logic(10);
//      System.out.printf("\n");
//      logic(17);
//         }
    
// } 
 // problem 1 
 // multiplication of table by using method....

//  public class metd{
//     static void pattern( int n){
//         for(int i=1; i<=n ; i++ ){
//             for( int j=1;j<=i;j++){
//                 System.out.printf("*");
//             }
//             System.out.printf("\n");
//         }
//     }
//     public static  void main(String[] args){
//         pattern(7);
//          System.out.printf("\n");
//          pattern(4);
//     }
//  }

//  problem 2
//  Q-> print the pattern using method (right angle traingle)

// public class metd{
//     static int sumRec( int n){
//         int sum=0;
//         if(n==0){
//           System.out.println(" 0 is not an natural number");
//         }
//         else{
//             for(int i=1;i<=n;i++){
//                  sum= sum+i;
//             }
            
//         }
//         return sum;
//     }
//     public static void main(String[] args){
//         int x=0;
//         int b=sumRec(x);
//         System.out.println(b);
//     }
// }

// problem 3....
// Q-> sum of first n natural number.....


// public class metd{
//     static int fib(int n){
//         if(n==1){
//             return 0;
//         }
//         else if(n==2){
//             return 1;
//         }
//         else{
//             return fib(n-1) + fib(n-2);
//         }

//     }
//     public static void main(String[] args){
//         int num=9;
//         int c=fib(num);
//         System.out.println(c);
//     }
// }

// problem 4
// Q-> fibbonaci number  using recurssion method ......


public class metd{
static void add(int a.int b){
    System.out.println(a+b);
}
Static void add(int a,int b,int c){
    System.out.println(a+b+c);
}
public static void main(String[] args){
    add(2,3);
    add(3,6,8);
}
}