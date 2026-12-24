import java.util.*;

public class Subsum{
    public static void main(String[] args) {
        

          int []ans= {1,3,5,6,7,8,9,9,4};
          int count =0;

          for (int i=0; i<ans.length;i++){
              count =count+ans[i];
          }
          System.out.println("Num:"+ count);
    }
}