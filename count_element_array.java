public class count_element_array {
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,2,3,4,5,6,2,3,4,5};
        int element =2;
        int count=0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]==element){
                count++;
            }
        }
        System.out.println("The element " + element + " appears " + count + " times in the array.");
    }
}
