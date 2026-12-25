import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner  sc=new Scanner(System.in);
        System.out.println("Enter the total numbers");
        int n=sc.nextInt();

        int[] nums =new int[n];
        System.out.println("Enter  "+ n+" numbers");

        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();            
        }
        System.out.println("Enter the target number");
        int target=sc.nextInt();
        
        int indec1,indec2;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int sum=nums[i]+nums[j];
                //System.out.println(i+","+j+"sum"+sum);
                if(sum == target){
                    System.out.println("["+i+","+j+"]");
                    int[] indecs= {i,j};
                    break;
                }
                
                 System.out.println(nums.length);

            }
        }


        
    }
    
}
