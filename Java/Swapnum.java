public class Swapnum {
    public static void main(String[] args) {
        int n=10;
        int m=20;

        System.out.println("Before swapping :"+n+", n= "+m);

        int temp= n;
        n=m;
        m=temp;
        System.out.println("After swapping "+n+", n= "+m);
    }
    
}
