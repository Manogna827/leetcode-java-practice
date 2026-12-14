
class Solution {

    // Approach 1: Using indexOf()
    // Time Complexity: O(n)
    // Space Complexity: O(n)

    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int left = 0, right = arr.length - 1;
        String vowels = "aeiouAEIOU";

        while (left < right) {
            while (left < right && vowels.indexOf(arr[left]) == -1) {
                left++;
            }

            while (left < right && vowels.indexOf(arr[right]) == -1) {
                right--;
            }

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }
}

/*
Approach 2: Using explicit vowel comparisons

Time Complexity: O(n)
Space Complexity: O(n)*/

class Solution {

    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int left = 0, right = s.length() - 1;

        while (left < right) {

            while (left < right &&
                !(arr[left]=='a'||arr[left]=='e'||
                  arr[left]=='i'||arr[left]=='o'||
                  arr[left]=='u'||arr[left]=='A'||
                  arr[left]=='E'||arr[left]=='I'||
                  arr[left]=='O'||arr[left]=='U')) {
                left++;
            }

            while (left < right &&
                !(arr[right]=='a'||arr[right]=='e'||
                  arr[right]=='i'||arr[right]=='o'||
                  arr[right]=='u'||arr[right]=='A'||
                  arr[right]=='E'||arr[right]=='I'||
                  arr[right]=='O'||arr[right]=='U')) {
                right--;
            }

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }
}

