public class binary_search {
    public static int binarySearch(int[] arr,int target){
        int start = 0;
        int end = arr.length-1;
        int mid= start+(end-start)/2;
        while(start<=end){
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<target){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return -1;

    }
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        int target = 30;
        System.out.println("Index of " + target+ " is: " + binarySearch(arr,target));
    }
}
