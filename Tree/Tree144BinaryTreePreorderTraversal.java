package Tree;

import java.util.*;

public class Tree144BinaryTreePreorderTraversal {

    class Solution {
        final List<Integer> recursiveList = new ArrayList<>();

        /**
         * 下面2017年lintcode tree 66BinaryTreePreorderTraversal 和我2026写的一样，
         * 都用了一个返回void的helper，都没有2022这个精炼
         */
        public List<Integer> recursive(TreeNode root) {
            if (root == null) {
                return recursiveList;
            }
            recursiveList.add(root.val);
            recursive(root.left);
            recursive(root.right);
            return recursiveList;
        }

        /**
         * 2017感慨：7/30/2017 还是不会写, 看来要死记硬背了
         * 2022 Feb 似乎写的也很顺当
         * 2026年瞬间写出
         */
        public List<Integer> stack(TreeNode root) {
            List<Integer> output = new ArrayList<>();
            if (root == null) {
                return output;
            }
            Deque<TreeNode> stack = new ArrayDeque<>();
            stack.push(root);
            while (!stack.isEmpty()) {
                TreeNode curr = stack.pop();
                output.add(curr.val);
                if (curr.right != null) {
                    stack.push(curr.right);
                }
                if (curr.left != null) {
                    stack.push(curr.left);
                }
            }
            return output;
        }

        /**
         * Approach 2: Morris traversal
         * 2026直接放弃
         * https://www.youtube.com/watch?v=wGXB9OWhPTg
         */
        public List<Integer> Morris(TreeNode root) {
            TreeNode curr = root;
            List<Integer> output = new ArrayList<>();
            while (curr != null) {
                // 什麼時候寫入output? 爲什麼是左邊null才寫?
                if (curr.left == null) {
                    output.add(curr.val);
                    curr = curr.right;
                } else { //遍歷左子樹
                    TreeNode predecessor = curr.left;
                    while (predecessor.right != curr && predecessor.right != null) { //find the predecessor
                        predecessor = predecessor.right;
                    }
                    if (predecessor.right == curr) {
                        predecessor.right = null;
                        curr = curr.right;
                    } else { // processor.right == null;爲何這個時候寫入output? 要寫左子樹了, 先把父親節點寫入
                        output.add(curr.val);
                        predecessor.right = curr;
                        curr = curr.left;
                    }
                }
            }
            return output;
        }
    }

    public static class LintTree66BinaryTreePreorderTraversal {
        public class Recursive {
            public ArrayList<Integer> preorderTraversal(TreeNode root) {
                ArrayList<Integer> results = new ArrayList<>();
                if (root == null) {
                    return results;
                }
                traverse(root, results);
                return results;
            }
            private void traverse(TreeNode head, ArrayList<Integer> results) {
                if (head == null) {
                    return;
                }
                results.add(head.val);
                traverse(head.left, results);
                traverse(head.right, results);
            }
        }
    }
}
