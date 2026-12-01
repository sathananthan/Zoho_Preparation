
import java.util.*;

public class Subsets {

    public static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(nums, 0, current, result);

        return result;
    }

    private static void backtrack(
            int[] nums,
            int start,
            List<Integer> current,
            List<List<Integer>> result) {

        // Store a copy of the current subset
        result.add(new ArrayList<>(current));

        // Try every remaining element
        for (int i = start; i < nums.length; i++) {

            // Choose
            current.add(nums[i]);

            // Explore next choices
            backtrack(nums, i + 1, current, result);

            // Undo the choice (backtrack)
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        List<List<Integer>> answer = subsets(nums);

        System.out.println(answer);
    }
}
