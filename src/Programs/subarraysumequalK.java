package Programs;

import java.util.HashMap;

public class subarraysumequalK{





        public static int subarraySum(int[] nums, int k) {
            HashMap<Integer, Integer> map = new HashMap<>();
            map.put(0, 1);

            int count = 0;
            int prefixSum = 0;

            for (int num : nums) {
                prefixSum += num;

                // Check if (prefixSum - k) exists
                if (map.containsKey(prefixSum - k)) {
                    count += map.get(prefixSum - k);
                }

                // Store current prefix sum
                map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
            }

            return count;
        }

        public static void main(String[] args) {
            int[] arr = {1, 1, 1};
            int k = 2;

            int result = subarraySum(arr, k);
            System.out.println("Count of Subarrays with Sum = " + k + " is: " + result);
        }
    }



