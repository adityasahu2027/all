public class min_element_arr {
    public static void main(String[] args) {
        int arr[]={4,2,3,4,8};
        int min = arr[0];
        for(int i= 0;i<arr.length;i++){
            if(min>arr[i]){
                min = arr[i];
            }
            
        }
        System.out.println(min);
    }
}
