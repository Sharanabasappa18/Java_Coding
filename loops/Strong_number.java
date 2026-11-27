import java.util.Scanner;
class Strong_number{
    public static void main (String[] args){
        System.out.println("Enter a number ");
        int num;
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();

        int temp=num;
        int sumofallvariable=0;
        int lastdigit=0;

        while(num>0){
            lastdigit=num%10;
            sumofallvariable=sumofallvariable+factorial(lastdigit);
            num=num/10;
        }
        if(sumofallvariable==temp){
            System.out.println(temp+"is a strong number");
        }
        else{
            System.out.println(temp+"is not a strong number ");
        }

    }
    static int factorial(int n){
        int fact=1;
        for (int i=1;i<=n;i++) {
            fact=fact*i;
        }
        return fact;
    }
}