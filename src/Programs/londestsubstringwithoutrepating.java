package Programs;

import java.util.HashSet;

public class londestsubstringwithoutrepating {



        public static int lengthOfLongestSubstring(String s) {
            HashSet<Character> set = new HashSet<>();

            int left = 0;
            int maxLength = 0;

            for (int right = 0; right < s.length(); right++) {
                // If duplicate found, remove from left until unique
                while (set.contains(s.charAt(right))) {
                    set.remove(s.charAt(left));
                    left++;
                }

                set.add(s.charAt(right));
                maxLength = Math.max(maxLength, right - left + 1);
            }

            return maxLength;
        }

        public static void main(String[] args) {
            String input = "pwwkew";
            int result = lengthOfLongestSubstring(input);

            System.out.println("Longest Substring Length: " + result);
        }
    }



