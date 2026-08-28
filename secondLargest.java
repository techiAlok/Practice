package Day00;
public class secondLargest {
    public static void main(String[] args) {
        int[] arr1 = {5,2,9,1,7,3};
        int[] arr2 = {2,9,7,5};
        int[] arr3 = {10,5,8,3};
        System.out.println(secondLargest(arr1));
        System.out.println(secondLargest(arr2));
        System.out.println(secondLargest(arr3));
    }
    //Array should be non-empty and valid
    public static int secondLargest(int[] arr) {
        int l=arr[0], sl=arr[1];
        for(int i=1;i<arr.length;i++){
            if(arr[i] > l){
                int temp = l;
                l = arr[i];
                sl = temp;
            } else if(arr[i] > sl && arr[i]<l){
                sl=arr[i];
            }
        }
        return sl;
    }
}
