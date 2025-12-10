package Programs;

import java.util.Arrays;

public class productexceptself {




        public static int[] productExceptSelf(int[] nums) {
            int n = nums.length;
            int[] result = new int[n];

            // Step 1: Prefix products
            result[0] = 1;
            for (int i = 1; i < n; i++) {
                result[i] = result[i - 1] * nums[i - 1];
            }

            // Step 2: Suffix products
            int suffix = 1;
            for (int i = n - 1; i >= 0; i--) {
                result[i] = result[i] * suffix;
                suffix *= nums[i];
            }

            return result;
        }

        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4};

            int[] result = productExceptSelf(arr);
            System.out.println("Product of Array Except Self: " + Arrays.toString(result));
        }
}


