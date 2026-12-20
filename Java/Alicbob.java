 public  class Alicbob {
    public static void main (String[] args){
    
        int[] arr = {1, 2, 3, 4, 5, 10, 20, 30};

        int singleSum = 0;
        int doubleSum = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] >= 0 && arr[i] <= 9) {
                singleSum += arr[i];
            }
            else if (arr[i] >= 10 && arr[i] <= 99) {
                doubleSum += arr[i];
            }
        }

        System.out.println("Single digit sum: " + singleSum);
        System.out.println("Double digit sum: " + doubleSum);
}
}
