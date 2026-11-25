
// import java.util.Scanner;

// class Multiplication
// {
//     public static void main(String[] args) {
//         int mul=1;
//         for(int i=1;i<=5;i++)
//         {
//             mul=mul*i;
//         }
//         System.out.println(mul);
//     }
// }

// // factorial number
// class Factorial{
//     public static void main(String[] args) {
//         int num;
//         System.out.println("Enter a number: ");
//         Scanner sc=new Scanner(System.in);
//         num=sc.nextInt();
//         System.out.println("The factorial of "+num+"is"+factorialof(num));
//     }
//     static int factorialof(int n) {
//         int fact=1;
//         for (int i=1;i<=n;i++){
//             fact=fact*i;

//         }
//         return fact;
//     }
// }


// finding 1 to 10 factorial of numbers 
class Factorial2{
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println("The factorial of "+ i +" is "+ factorialof(i));
        }
    }
    static int factorialof(int n) {
        int fact=1;
        for (int i = 1; i <+n; i++) {
            fact=fact*i;
        }
        return fact;
    }
}