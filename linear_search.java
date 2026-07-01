public class linear_search {
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        int target = 7;
        for(int i = 0;i<=arr.length-1;i++){
            if(arr[i]==target){
                System.out.println("Element found at index: "+i);
                return;
            }
        }
        System.out.println("Element not found");
    }
}
