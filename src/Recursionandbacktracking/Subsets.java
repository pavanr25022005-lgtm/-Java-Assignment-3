package Recursionandbacktracking;
import java.util.ArrayList;
import java.util.List;

public class Subsets {

    public static void generateSubsets(int[] nums, int index, List<Integer> current) {
        if (index == nums.length) {
            System.out.println(current);
            return;
        }

        // Include current element
        current.add(nums[index]);
        generateSubsets(nums, index + 1, current);

        // Exclude current element
        current.remove(current.size() - 1);
        generateSubsets(nums, index + 1, current);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<Integer> current = new ArrayList<>();

        generateSubsets(nums, 0, current);
    }
}