import java.util.Scanner;
public class Dec23 {
    public static void main(String[] args) {
        int[] a= {1,2,3,4};
        int sum=0;
        int product=1;
        Scanner inputNum =new Scanner(System.in);

        System.out.println("enter number: ");
        int n=inputNum.nextInt();


        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
        

        }
        for(int i=1;i<=n;i++){
        
            product=product*i;

        }
        System.out.println(sum);
        System.out.println("Facorial of " +n+"is ="+product);

    }
    
}
