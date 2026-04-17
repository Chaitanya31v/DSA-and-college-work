
public class binary_conversion{
    public static void main(String[] args) {
        int num = 20;

        String temp = "";
        while(num != 0){
            temp += (num%2);
            num = num/2;
        }

        System.out.println(temp);
        
        String s = "";
        for (int i = temp.length()-1; i >= 0 ; i--) {
            s += temp.charAt(i);
        }
        System.out.println(s);
        
    }
}