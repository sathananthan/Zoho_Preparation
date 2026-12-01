
import java.util.*;

public class Main {

    public static List<List<Integer>> combinationSum(
            int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(nums);

        backtrack(nums, target, 0, current, result);

        return result;
    }

    private static void backtrack(
            int[] nums,
            int remaining,
            int start,
            List<Integer> current,
            List<List<Integer>> result) {

        // Target reached: save this combination
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < nums.length; i++) {

            // No need to try larger numbers
            if (nums[i] > remaining) {
                break;
            }

            // Choose
            current.add(nums[i]);

            // Explore: i allows reuse of the same number
            backtrack(
                nums,
                remaining - nums[i],
                i,
                current,
                result
            );

            // Undo
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] nums = {2, 5, 6, 9};
        int target = 9;

        List<List<Integer>> answer =
                combinationSum(nums, target);

        System.out.println(answer);
    }
}
