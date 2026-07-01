public class count_words {
    public static void main(String[] args) {
        String str = "hello world this is a test";
        String[] words = str.split(" ");
        int wordCount = words.length;
        System.out.println(wordCount);
    }
}
