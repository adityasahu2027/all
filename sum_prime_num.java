public class sum_prime_num {
    public static void main(String[] args) {
        int n =10;
        int sum =0;
        for(int i=2;i<=n;i++){
            boolean isPrime = true;
            for(int j=2;j*j<=i;j++){
                if(i%j==0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime){
                sum += i;
            }
        }
        System.out.println("Sum of prime numbers up to " + n + " is: " + sum);
    }
}
