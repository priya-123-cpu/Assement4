package Programs;

public class findduplicatenumber {



        public static int findDuplicate(int[] nums) {
            // Phase 1: Detect cycle
            int slow = nums[0];
            int fast = nums[0];

            do {
                slow = nums[slow];
                fast = nums[nums[fast]];
            } while (slow != fast);

            // Phase 2: Find the entrance to the cycle (duplicate number)
            slow = nums[0];

            while (slow != fast) {
                slow = nums[slow];
                fast = nums[fast];
            }

            return slow; // or fast
        }

        public static void main(String[] args) {
            int[] arr = {1, 3, 4, 2, 2};

            int result = findDuplicate(arr);
            System.out.println("Duplicate Number: " + result);
        }
    }


