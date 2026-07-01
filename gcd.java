public class gcd {
    public static void main(String[] args) {
        int a=12;
        int b=18;
        int gcd = 1;
        for(int i=1;i<Math.min(a,b);i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        System.out.println("GCD of " + a + " and " + b + " is: " + gcd);

        // 2nd method-> efficient method-> Euclidean algorithm
        int x =12;
        int y=18;
        while(y!=0){
            int temp =y;
            y = x%y;
            x = temp;
        }
        System.out.println("GCD of " + a + " and " + b + " is: " + x);
    }
}
