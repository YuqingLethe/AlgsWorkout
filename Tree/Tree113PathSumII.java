package Tree;

import java.util.ArrayList;
import java.util.List;

public class Tree113PathSumII {

    /**
     * 2017/6/16 答案上处理方法有两个不同,大致思路是一样的 http://www.jiuzhang.com/solution/binary-tree-path-sum/
     * 一是用sum来比较和target大小
     * 二是左右节点在进入helper之前就先加入list里面了.
     */
    class Lint376BinaryTreePathSum_June2017 {
        public List<List<Integer>> binaryTreePathSum(TreeNode root, int target) {
            List<List<Integer>> results = new ArrayList<>();
            if (root == null) {
                return results;
            }
            ArrayList<Integer> list = new ArrayList<>();
            helper(root, target, list, results);
            return results;
        }
        private void helper(TreeNode root,
                            int target,
                            ArrayList<Integer> list,
                            List<List<Integer>> results) {

            list.add(root.val);
            target -= root.val; //这个想法是对的, 不能等target为0再加入results, 那样左右节点会加两次

            if (target == 0 && root.left == null && root.right == null) {
                results.add(new ArrayList<Integer>(list));
                // 注意这里不能return，因为还可能有别的path
            }
            // if (target < root.val) {  //这个不能有, 万一节点有负数呢!!!!!
            //     return;
            // }

            if (root.left != null)  {
                helper(root.left, target - root.val, list, results);
            }
            if (root.right != null)  {
                helper(root.right, target - root.val, list, results);
            }
            list.remove(list.size() - 1); //每次add进list里面后都要删掉, 即便print进了results里面也要记得删除
        }
    }

    /**
     * 这个采用了“在调用递归之前先 add，递归返回后立刻 remove（Pre-order/Edge-based backtracking）”的写法，导致代码里出现了三处重复逻辑
     * 因为sum在进入DFS前就减少了，所以list也要提前加好，有点啰嗦
     */
    class Iterative_2026 {
        // 这个不好，如果很多invocate的话就乱了，应该放在pathSUm里面并且传递给dfs！！！
        private final List<List<Integer>> badResult = new ArrayList<>(); // 这个不好，如果很多invocate的话就乱了，应该放在pathSUm里面并且传递给dfs！！！
        public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
            List<List<Integer>> result = new ArrayList<>();
            if (root == null) {
                return result;
            }
            List<Integer> list = new ArrayList<>();

            // Recursively check each path and compare sum with targetSum, add to results list if needed
            list.add(root.val);
            dfs(root, targetSum - root.val, list, result);
            return result;
        }

        private void dfs(TreeNode root, int remaining, List<Integer> list, List<List<Integer>> result) {
            if (root == null) {
                return;
            }
            // System.out.println("root.val=" + root.val + " remaining=" + remaining + "list.size=" + list.size());
            if (remaining == 0 && root.left == null && root.right == null) {
                List<Integer> validPath = new ArrayList<>(list);
                result.add(validPath);
                return;
            }
            if (root.left != null) {
                list.add(root.left.val);
                dfs(root.left, remaining - root.left.val, list, result);
                list.remove(list.size() - 1);
            }
            if (root.right != null) {
                list.add(root.right.val);
                dfs(root.right, remaining - root.right.val, list, result);
                list.remove(list.size() - 1);
            }

        }
    }
}
