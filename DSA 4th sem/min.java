public class min {
    public static void main(String[] args) {

        int[] arr = {5,3,5,7,8,3,1,4,1,2,6,4,8,9,89};
        int a = arr[0];
        int position = 0 ;
        for (int i = 1; i < arr.length; i++) {
                if (arr[i] < a) {
                    a = arr[i];
                    position = i;
                }
        }
        System.out.println(a);
        System.out.println("index : "+ position);
    }  
}
//home work problrm j and k from code forces sheet 3