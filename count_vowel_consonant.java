public class count_vowel_consonant {
    public static void main(String[] args) {
        String str = "hello world";
        int vowelCount = 0;
        int consonantCount = 0;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if (ch == ' ') {
        continue;
    }
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
                vowelCount++;
            } else {
                consonantCount++;
            }
        }
        System.out.println("Vowels: " + vowelCount);
        System.out.println("Consonants: " + consonantCount);
    }
}
