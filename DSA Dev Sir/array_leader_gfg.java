public class array_leader_gfg {
    public static void main(String[] args) {
        boolean flag = true;
        int[] arr = new int[] { 16, 17, 4, 3, 5, 2 };
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                flag = true;
                if (flag == true) {
                    if (arr[i] < arr[j]) {
                        flag = false;
                        break;
                    }
                }
            }
            if (flag == true) {
                System.out.print(arr[i] + " ");
            }
        }
//-----------------------------------------------
int temp;

int ans[] = new int[arr.length];

for (int i = arr.length; i > 0; i--) {
    if(arr[i] < arr[i-1]){
        
    }
}
    }
}
