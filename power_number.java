public class power_number {
    public static void main(String[] args) {
        int base = 6;
        int exponent = 3;
        int result = 1;
        for(int i=1;i<=exponent;i++){
            result = result * base;
        }
        System.out.println(result);
    }
}
