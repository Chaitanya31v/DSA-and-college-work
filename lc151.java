    // import java.util.Scanner;

    // public class lc151 {
    //     public static void main(String[] args) {
    //         Scanner sc = new Scanner(System.in);
    //         System.out.println("hii");String s = sc.nextLine();
    //         s = s.trim();
    //         //int j = s.length()-1;
    //         //int i = 0;
            

    //         // while(i <= j){
    //         //     char temp = arr[i];
    //         //     arr[i] = arr[j];
    //         //     arr[j] = temp;
    //         //     i++;
    //         //     j--;
    //         // }
        
    //         String newstr = "";
    //             int flag = s.length();
    //             s = new String(arr);
    //             for (int i = s.length() - 1; i >= 0; i--) {
    //                 if(s.charAt(i) == ' '){
    //                     newstr = newstr + s.substring(i+1,flag) + " ";
    //                         if(i != 0)
    //                             flag = i-1;
    //                 }
    //             }
            
    //             char [] arr = newstr.toCharArray();
    //         for (int k = 0; k < arr.length; k++) {
    //             if(arr[k] != ' '){
    //                 System.out.print(arr[k]);
    //             }
    //             else{
    //                 System.out.print(' ');

    //                 while(k+1 < arr.length && arr[k+1] == ' ' ){
    //                     k++;
    //                 }
                        
    //                 }
                
    //             }
            
                
    //         }
    //     }

    import java.util.Scanner;

public class lc151 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("hii");
            String s = sc.nextLine().trim();

            char[] arr = s.toCharArray();

            // 🔹 Step 1: Remove extra spaces (build clean string)
            StringBuilder cleaned = new StringBuilder();

            for (int k = 0; k < arr.length; k++) {
                if (arr[k] != ' ') {
                    cleaned.append(arr[k]);
                } else {
                    cleaned.append(' ');
                    while (k + 1 < arr.length && arr[k + 1] == ' ') {
                        k++;
                    }
                }
            }

            // convert back to string
            s = cleaned.toString();

            // 🔹 Step 2: Reverse words using your logic
            StringBuilder newstr = new StringBuilder();
            int flag = s.length();

            for (int i = s.length() - 1; i >= 0; i--) {
                if (s.charAt(i) == ' ') {
                    newstr.append(s.substring(i + 1, flag)).append(" ");
                    flag = i;
                }
            }

            // add first word
            newstr.append(s.substring(0, flag));

        // 🔹 Final output
        System.out.println(newstr.toString());
    }
}