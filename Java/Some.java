public class Some {
      public static void main (String[] args){
        int num= 986754321;
        int rev=0;
        while (num>0){
            int rem =num%10;
            rev= rev*10+rem;
            num/=10;
        }
        System.out.println( " Reverse Number "+rev);
    }
}
// git add .
// git commit -m "Add Reverse Integer program"
// git push origin main
    

