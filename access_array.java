public class access_array {
    public static void main(String[] args){
        //mathod1
        int[] a = { 1, 2, 3, 4,5};
        for (int i =0; i < a.length; i++){
            System.out.println(a[i]);
        }

        //method2
        int[] b = new int[3];
        b[0]=40;
        b[1] = 50;
        b[2] = 60;

        System.out.println("Method 2");
        for (int i =0 ; i < b.length; i++){
            System.out.println(b[i]);
        }
    }
}
