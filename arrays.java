public class arrays {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        // reverse(nums);
        // for(int i = 0; i < nums.length; i++){
        //     System.out.print(nums[i]+" ");
        // }
        pairsInAnArray(nums);
    }

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int key) {
        int start = 0;
        int last = arr.length - 1;
        while (start <= last) {
            int mid = (start + last) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) {
                start = mid + 1;
            } else {
                last = mid - 1;
            }
        }
        return -1;
    }

    public static void reverse(int[] arr){
        int first = 0;int last = arr.length-1;
        while(first<last){
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first++;
            last--;
        }
    }

    public static void pairsInAnArray(int[] arr){
        int tpairs = 0;
        for (int i = 0; i<arr.length; i++){
            int currEl = arr[i];
            
            for (int j = i+1; j<arr.length; j++){
                System.out.print("("+currEl+","+arr[j]+")");
                tpairs++;
            }
            System.out.println();
        }
        System.out.println("Total pairs = "+tpairs);
    }

    
}