package Tree;

import Utility.PrintDataStructure;

import java.util.*;

public class Tree112PathSum {

    /**
     * 2020， 2021， 2026 recursive都一样
     */
    class Recursive {
        public boolean hasPathSum2021(TreeNode root, int targetSum) {
            //忘記corner case root == null
            if (root == null) {
                return false;
            }
            if (root.left == null && root.right == null && root.val == targetSum) {
                return true;
            }
            return hasPathSum2021(root.left, targetSum - root.val) || hasPathSum2021(root.right, targetSum - root.val);
        }
    }
    class Iterative {

        /**
         * 2026 还不如2020和2021
         * 1. 突破卡点（遍历策略）：原本卡住是因为总想判断当前节点的另一个子节点有没有被访问/入栈，试图手动控制回溯时机。
         * 看了答案才发现，只要把非空的左右子节点都无脑压栈即可，不需要刻意维持某种遍历规律。
         * 2. 状态绑定（核心机制）：
         * 同时，入栈的对象必须把节点和截至该节点的累计路径和（currentSum）绑定在一起。因为栈里同时存了多条分支的待访问节点，
         * 单靠一个全局的 currSum 做加减根本无法准确追踪（回溯时不知道该减去多少）。
         * 3. 本质总结（架构对比）：换句话说，这种迭代法不是靠栈的弹出顺序来隐式维护（maintain）一条动态路径，
         * 而是让每个入栈节点自带当前的路径和快照，从而把路径状态（state）独立固化在每个元素里。
         * 4. 一个技巧，不需要创建新的class=TreeNode+Sum，只需写两个stack即可
         */
        /**
         * 20211110
         * 1. 因爲targetSum根據node的去留改變, 所以直接也放在stack屬性裏面, 或者sum另外建立一個stack
         * 2. iteration即便DFS也要遇到node就把左右孩子都加進stack裏面
         */
        /**
         * 2020
         * My Original Thoughts
         * https://leetcode.com/problems/path-sum/discuss/36519/My-Java-solutions-using-Recursion-and-Iteration-(Queue-and-Stack)
         *
         * 20200316又没写出来这个。写出来的思路有:
         * 1. 先判断叶子节点左右都是null的条件
         * 2. 需要一个TreeNode Stack来帮助trace父节点 2026这一点都没想到！！！！
         * 难点(没想明白的）
         * 1. 怎样得知我们已经遍历了左节点还是右节点？还需要一个boolean stack来告诉我们吗？
         *      答：并不用，要搞清楚每个stack到底装什么，每个节点判断完毕不是path就挨个pop，左右不用管，
         * 2. 什么是终结条件？
         *     答： 终结条件和中间的memory设计有关。但主旨是treenode里面还有，说明还有可能的path，所以不结束。
         * 3. 需要sum stack吗？还是只需要记录当前的值？
         *     答：sum stack的用法要根据node stack的用法来决定
         */

        public boolean useStack(TreeNode root, int targetSum) {
            if (root == null) {
                return false;
            }
            // 因爲targetSum根據node的去留改變, 所以直接也放在stack屬性裏面, 或者sum另外建立一個stack
            Stack<TreeNode> nodeStack = new Stack<>();
            Stack<Integer> sumStack = new Stack<>();
            nodeStack.push(root);
            sumStack.push(targetSum);

            while (!nodeStack.isEmpty()) {
                TreeNode curr = nodeStack.pop();
                int sum = sumStack.pop();

                if (curr.left == null && curr.right == null && curr.val == sum) {
                    return true;
                }
                if (curr.left != null) {
                    nodeStack.push(curr.left);
                    sumStack.push(sum - curr.val);
                }
                if (curr.right != null) {
                    nodeStack.push(curr.right);
                    sumStack.push(sum - curr.val);
                }

            }
            return false;
        }

        /**
         * 同Stack一模一樣, 因爲是DFS
         */
        public boolean useQueue2021(TreeNode root, int targetSum) {
            if (root == null) {
                return false;
            }
            Queue<TreeNode> nodeQ = new LinkedList<>();
            Queue<Integer> sumQ = new LinkedList<>();
            nodeQ.add(root);
            sumQ.add(targetSum);

            while (!nodeQ.isEmpty()) {
                TreeNode curr = nodeQ.remove();
                Integer sum = sumQ.remove();
                if (curr.left == null && curr.right == null && curr.val == sum) {
                    return true;
                }
                if (curr.left != null) {
                    nodeQ.add(curr.left);
                    sumQ.add(sum - curr.val);
                }
                if (curr.right != null) {
                    nodeQ.add(curr.right);
                    sumQ.add(sum - curr.val);
                }
            }
            return false;
        }

    }

    /**
     * 20211110 第一思路竟然和2020年一樣, 感覺不需要左右節點都進stack.結果沒做出來.直到找到下面代碼纔知道那樣有多麻煩
     * https://leetcode.com/problems/path-sum/discuss/36440/non-recursive-using-two-stacks-java
     * 2026懒得看了
     */
    static class iterationLoadLeftChildOnly {
        public static void main(String[] args) {
            Integer[] tree = {5,4,8,11,null,13,4,7,3,null,null,null,1};
            int targetSum = 22;

            TreeNode root = TreeNode.createTreeByArray(tree);
            System.out.println(hasPathSum(root, targetSum));
        }
        public static boolean hasPathSum(TreeNode root, int targetSum) {
            if(root==null) return false;
            Stack<TreeNode> nodes = new Stack<TreeNode>();
            Stack<Integer> numbers = new Stack<Integer>();
            nodes.push(root);
            numbers.push(targetSum - root.val);
            TreeNode node = root;

            while(!nodes.isEmpty()){
                System.out.println("---- Start of while ----");
                print(nodes, numbers);
                if(node.left==null && node.right==null && numbers.peek()==0) return true;
                if(node.left!=null){
                    node=node.left;
                    nodes.push(node);
                    numbers.push(numbers.peek()-node.val);
                }
                else{
                    System.out.println("IN ELSE");
                    node=null;
                    while(node==null && !nodes.isEmpty()){
                        node=nodes.pop().right;
                        if(node!=null){
                            int temp= numbers.pop();
                            numbers.push(temp-node.val);
                            nodes.push(node);
                        }
                        else numbers.pop();
                        print(nodes, numbers);
                    }
                }
                System.out.println("---- End of while ---- ");
                if (node == null) {
                    System.out.println("node=null");
                } else {
                    System.out.println("node.val=" + node.val);
                }
                print(nodes, numbers);
            }
            return false;
        }

        private static void print(Stack<TreeNode> treeStack, Stack<Integer> integerStack) {
            TreeNode.printTreeNodeStack(treeStack);
            PrintDataStructure.printIntegerStack(integerStack);
        }
    }
}
