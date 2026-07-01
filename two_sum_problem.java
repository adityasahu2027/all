public class two_sum_problem {
    
    public static void main(String[] args){
        int [] arr = {2,7,11,15};
        int target = 9;
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    sum = arr[i]+arr[j];
                    System.out.println("index : ["+i+","+j+"]");
                    System.out.println("sum : "+sum);
                }
            }
        }
        
            
    }
}
