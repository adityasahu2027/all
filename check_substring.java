public class check_substring {
    public static void main(String[] args) {
        String str ="hello world";
        String substr = "world";
        if(str.contains(substr)){
            System.out.println("The substring is present in the string.");
        }else{
            System.out.println("The substring is not present in the string.");
        }
        
    }
}
