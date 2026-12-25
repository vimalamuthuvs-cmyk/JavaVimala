public class Patterns {
    public static void main(String[] args){
        int rowCount =5;
        int spaceCount,starCount;
        for(int i=1;i<=rowCount;i++){

            spaceCount=rowCount-i;
            
            printSpace(spaceCount);
          
            starCount=(2*(i-1))+1;
           
            printStar(starCount);
            
            
           // System.out.println(spaceCount);
            //System.out.println(starCount);
            
        }
    }

    public static void printSpace(int spaceCount){
        for(int i=spaceCount;i>=1;i--){
            System.out.print(" ");
        }

    }
    public static void printStar(int starCount){
        
        for(int i=1;i<=starCount;i++){
            System.out.print("*");
        }
        System.out.println("");
        
    }

    
}
