public class perfect_num {
    public static void main(String[] args) {
        int num =28;
        int sum = 0;
        //yha 28 ko include nhi kr rhe h kyuki 28 khud apka divisor nhi h
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum = sum+i;
            }
        }
        if(sum==num){
            System.out.println("Perfect number");
        }else{
            System.out.println("Not a perfect number");
        }
    }
}
