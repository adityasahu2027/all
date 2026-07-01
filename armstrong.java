public class armstrong {
    public static void main(String[] args) {

        int n = 153;
        int original = n;
        int sum = 0;
        int count = 0;

        // Count digits
        int temp = n;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        // Calculate sum of powers
        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, count);
            temp = temp / 10;
        }

        if (sum == original)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
    }
} 
