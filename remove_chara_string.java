public class remove_chara_string {
    public static void main(String[] args) {
        String str = "banana";
        char removechar = 'a';
        String result = "";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) != removechar){
                result += str.charAt(i);
            }
        }
        System.out.println("String after removing '" + removechar + "': " + result);
    }
}
