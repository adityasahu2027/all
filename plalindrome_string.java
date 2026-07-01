public class plalindrome_string {
    public static void main(String[] args) {
        String str = "acba";
        String reversed = "";
        for(int i=str.length()-1;i>=0;i--){
            reversed = reversed+str.charAt(i);
        }
        if(str.equals(reversed)){
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }

    }
}
