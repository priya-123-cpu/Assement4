package Programs;
import java.util.Arrays;

public class movezerotoend {




        public static void moveZeroes(int[] nums) {
            int index = 0; // Position to place the next non-zero

            // Step 1: Move all non-zero elements forward
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] != 0) {
                    nums[index] = nums[i];
                    index++;
                }
            }

            // Step 2: Fill remaining positions with 0
            while (index < nums.length) {
                nums[index] = 0;
                index++;
            }
        }

        public static void main(String[] args) {
            int[] arr = {0, 1, 0, 3, 12};

            moveZeroes(arr);
            System.out.println("Array after moving zeros: " + Arrays.toString(arr));
        }
    }


