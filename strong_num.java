public class strong_num {
    public static void main(String[] args) {
        int num = 145;
        int sum = 0;
        int temp = num;
        while(temp>0){
            int rem = temp%10;
            int fact=1;
            for(int i=1;i<=rem;i++){
                fact = fact*i;
            }
            sum = sum + fact;
            temp = temp/10;
        }
        if(sum == num){
            System.out.println("Strong Number");
        }else{
            System.out.println("Not a Strong Number");
        }
    }
}
