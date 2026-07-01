public class reverse_word_sentence {
    public static void main(String[] args){
        String str = "hello world java";                 // iss question me hume sentence ke words ko reverse karna hai but word ke       letters ko reverse nahi karna hai.
        String [] word = str.split(" ");
        for(int i=0;i<word.length;i++){
            String rev=" ";
            for(int j=word[i].length()-1;j>=0;j--){
                rev = rev+ word[i].charAt(j);
               
            }
            System.out.print(rev +" ");
            

        }
    }
}
