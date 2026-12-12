import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0, target, candidates, new ArrayList<>(), ans);
        return ans;
    }

    private void backtrack(int start, int remaining, int[] candidates,
                             List<Integer> current, List<List<Integer>> ans) {
        if (remaining == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }
            if (candidates[i] > remaining) {
                break;
            }

            current.add(candidates[i]);
            backtrack(i + 1, remaining - candidates[i], candidates, current, ans);
            current.remove(current.size() - 1);
        }
    }
}