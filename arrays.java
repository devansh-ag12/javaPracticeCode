public class arrays {
    public static void main(String[] args) {
        int[] nums = { 4,5,6,7,0,1,2,3 };
        // reverse(nums);
        // for(int i = 0; i < nums.length; i++){
        // System.out.print(nums[i]+" ");
        // }
        // pairsInAnArray(nums);
        // printSubarrays(nums);
        // System.out.println(maxSubarraySumKA(nums));
        // System.out.println(trappingRainwater(nums));
        // System.out.println(buyNSellStocks(nums));
        // System.out.println(checkDuplicate(nums));
        System.out.println(searchInRotatedArray(nums, 4));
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

    public static void reverse(int[] arr) {
        int first = 0;
        int last = arr.length - 1;
        while (first < last) {
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first++;
            last--;
        }
    }

    public static void pairsInAnArray(int[] arr) {
        int tpairs = 0;
        for (int i = 0; i < arr.length; i++) {
            int currEl = arr[i];

            for (int j = i + 1; j < arr.length; j++) {
                System.out.print("(" + currEl + "," + arr[j] + ")");
                tpairs++;
            }
            System.out.println();
        }
        System.out.println("Total pairs = " + tpairs);
    }

    public static void printSubarrays(int[] arr) {
        int tsubarr = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]);

                }
                tsubarr++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total no. of subarrays is: " + tsubarr);
    }

    public static int maxSubarraySumBF(int[] arr) { // Bruteforce approach
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int curSum = 0;
                for (int k = i; k <= j; k++) {
                    curSum += arr[k];
                }
                if (curSum > maxSum) {
                    maxSum = curSum;
                }
            }
        }
        return maxSum;
    }

    public static int maxSubarraySumPS(int[] arr) { // Prefix Sum
        int[] prefixArr = new int[arr.length];
        prefixArr[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefixArr[i] = prefixArr[i - 1] + arr[i];
        }
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int curSum = i == 0 ? prefixArr[j] : prefixArr[j] - prefixArr[i - 1];
                if (curSum > maxSum) {
                    maxSum = curSum;
                }
            }
        }
        return maxSum;
    }

    public static int maxSubarraySumKA(int[] arr) {

        int curSum = arr[0];
        int maxSum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            curSum = Math.max(arr[i], arr[i] + curSum);
            maxSum = Math.max(maxSum, curSum);
        }
        return maxSum;
    }

    // Important -- Trapping Rainwater
    public static int trappingRainwater(int[] height) {
        int n = height.length;
        int[] leftMax = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }
        int[] rightMax = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }
        int trappedWater = 0;
        for (int i = 0; i < height.length; i++) {
            int waterLevel = Math.min(rightMax[i], leftMax[i]);
            trappedWater += waterLevel - height[i];
        }
        return trappedWater;
    }

    // IMP -- Buy & Sell stocks
    public static int buyNSellStocks(int[] arr) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int i = 0; i < arr.length; i++) {
            if (buyPrice >= arr[i]) {
                buyPrice = arr[i]; // TC = O(n)
            } else {
                int profit = arr[i] - buyPrice;
                maxProfit = Math.max(profit, maxProfit);
            }
        }
        return maxProfit;
    }

    public static boolean checkDuplicate(int[] arr) {
        // Given an integer array nums, return true if any value appears at least twice
        // in the array, and return false if every element is distinct.
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int searchInRotatedArray(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[left] <= arr[mid]) {
                if (arr[mid] > target && arr[left] <= target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (arr[mid] < target && arr[right] >= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        System.out.println(target + " does not found in the array");
        return -1;
    }
}