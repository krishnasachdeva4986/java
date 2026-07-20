//                                              Assignment 5: Strong Numbers in a Range
// import java.util.Scanner;
// public class assignment1 {
//     public static int factorial(int num){
//         int fact=1;
//         for(int i=1;i<=num;i++){
//             fact*=i;
//         }
//         return fact;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int start = sc.nextInt();
//         int end = sc.nextInt();
//         for(int i=start;i<=end;i++){
//             int temp=i;
//             int sum=0;
//             if(temp==0){
//                 sum=1;
//             }else{
//                 while(temp>0){
//                     int digit=temp%10;
//                     sum+=factorial(digit);
//                     temp/=10;
//                 }
//             }
//             if(sum==i){
//                 System.out.println(i);
//             }
//         }
//         sc.close();
//     }
// }