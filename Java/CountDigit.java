public class CountDigit {
    public static void main(String[]args){
        int num= 1234545566;
        int count =0;
        while (num>0){
            count++;
            num =num/10;
        }
       System.out.print(" Total digit " +count);
    }
}
