// Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.

// There is only one repeated number in nums, return this repeated number.

// You must solve the problem without modifying the array nums and using only constant extra space.

 

// Example 1:

// Input: nums = [1,3,4,2,2]
// Output: 2
// Example 2:

// Input: nums = [3,1,3,4,2]
// Output: 3
// Example 3:

// Input: nums = [3,3,3,3,3]
// Output: 3

public class FindDuplicateNumber {
    public int findDuplicateNumber(int[] numbers){
        int slow = numbers[0];
        int fast = numbers[0];

        do{
            slow = numbers[slow];
            fast = numbers[numbers[fast]];
        } while (slow != fast);

        slow = numbers[0];
        while (slow != fast){
            slow = numbers[slow];
            fast = numbers[fast];
        }
        return slow;
    }
}
