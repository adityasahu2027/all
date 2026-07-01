public class count_num_digit {
    public static void main(String[] args){
        int n = 120009;
        int count = 0;
        while(n>0){
            n= n/10;
            count++;
        }
        System.out.println("The number of digits in the number is: " + count);
    }
}
