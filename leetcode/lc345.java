class Solution {
    public boolean isvowel(char ch){
        if(ch == 'a' || ch =='e' || ch == 'i' || ch == 'o' || ch == 'u' ||
           ch == 'A' || ch == 'E'|| ch == 'I' || ch == 'I' || ch == 'U' ){
            return true;
           }
           else{
            return false;
           }
    }
    public String reverseVowels(String s) {
        int i = 0;
        int j = s.length() - 1;
        char [] arr = s.toCharArray();
        char temp;
        while(i<j){
         if(!isvowel(s.charAt(i))){
            i++;
         }  
         else if(!isvowel(s.charAt(j))) {
            j--;
         } 
         else{
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
         } 
        }
         return new String(arr);
    }
}

public class lc345 {
    public static void main(String[] args) {
        Solution sc = new Solution();
        System.out.println("hiiii");
        System.out.println(sc.reverseVowels("hello"));
    }
}
// if (s.charAt(i) ==  'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u' ||
//                 s.charAt(i) == 'A' || s.charAt(i) == 'E' || s.charAt(i) == 'I' || s.charAt(i) == 'O' || s.charAt(i) == 'U') 