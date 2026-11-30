public class Find_the_Duplicate_Number {

    public static int findDuplicate(int[] nums) {

        // Phase 1: Find the meeting point inside the cycle
        int slow = 0;
        int fast = 0;

        while (true) {
            slow = nums[slow];
            fast = nums[nums[fast]];

            if (slow == fast) {
                break;
            }
        }

        // Phase 2: Find the entrance of the cycle
        slow = 0;

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 2, 2};

        int result = findDuplicate(nums);

        System.out.println("Duplicate number: " + result);
    }
}