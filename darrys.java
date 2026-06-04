import java.util.*;
public class darrys{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // int [][]arr=new int[2][4];

       
        // for(int i=0;i<2;i++){
        //     for(int j=0;j<4;j++){
        //       arr[i][j]=sc.nextInt();
        //     }
        // }
        // for(int i=0;i<arr.length;i++){
        //     for(int j=0;j<arr[0].length;j++){
        //       System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println(" ");
        // }

        //sum of each row 

        // int [][] arr=new int [2][4];
        // for(int i=0;i<arr.length;i++){
        //     for(int j=0;j<arr[0].length;j++){
        //       arr[i][j]=sc.nextInt();
        //     }
        // }
        // for(int i=0;i<arr.length;i++){
        //     int sum=0;
        //     for(int j=0;j<arr[0].length;j++){
        //         sum+=arr[i][j];
        //     }
        //     System.out.println("sum of row "+i+" is "+sum);
        // }


    // maximum element in the 2d array
     
    //    int [][]arr=new int[2][2];
    //    for(int i=0;i<2;i++){
    //     for(int j=0;j<2;j++){
    //         arr[i][j]=sc.nextInt();
    //     }
    //    }
    //     for(int i=0;i<2;i++){
    //         int max=arr[i][0];
    //         for(int j=0;j<2;j++){
    //             if(arr[i][j]>max){
    //                 max=arr[i][j];
    //             }
    //         }
    //         System.out.println("max of each row"+i+" "+ max);
    //     }

    //Reverse each row.......
//        int [][] arr=new int[2][2];
//        for(int i=0;i<2;i++){
//         for(int j=0;j<2;j++){
//             arr[i][j]=sc.nextInt();
//         }
//        }
//        for(int i=0;i<2;i++){
//         for(int j=0;j<2/2;j++){
//           int temp=arr[i][j];
//           arr[i][j]=arr[i][2-1-j];
//           arr[i][2-1-j]=temp;
//         }
//        }
//        for(int i=0;i<2;i++){
//         for(int j=0;j<2;j++){
//             System.out.println(arr[i][j] + " ");
//        }
//     }
//     }
// }

// sum of main diagonal elements in the 2d array

int n = sc.nextInt();
int [][]arr=new int [n][n];
int sum=0;
for(int i=0;i<n;i++){
    for(int j=0;j<n;j++){
        arr[i][j]=sc.nextInt();
    }
}
for(int i=0;i<n;i++){
    sum+=arr[i][i];
}
System.out.println("Sum of main diagonal elements: " + sum);
    }
}