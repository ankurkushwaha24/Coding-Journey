public class Checkprime {
    public static void main(String[]args){
        int n=133;
        if (n<=1)
            System.out.println(" false");
    
          for (int i=2; i*i<n;i++){
            if(n%i==0){
            System.out.println(" false");
            }else{
                          System.out.println(" true");

            }
        }
    }
}

