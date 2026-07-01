
public class remove_spaces {
    public static void main(String[] args) {
        String str = "hello this is test";
        String result = "";
        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
             if(ch == ' '){
                continue;
             }
          result += ch;
        }
        System.out.println(result);
    }
}
