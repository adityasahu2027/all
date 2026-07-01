public class binary_to_deci {
    public static void main(String[] args){
        int num = 1101;
        int decimal = 0;
        for(int i =0;num>0;i++){
            int rem =num%10;
            decimal = decimal+rem*(int)Math.pow(2,i);
            num = num/10;
        }
        System.out.println(decimal);
    }
}
