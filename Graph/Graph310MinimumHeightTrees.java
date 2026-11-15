package Graph;

import java.util.*;

/**
 * A tree is an undirected graph in which any two vertices are connected by exactly one path.
 *   In other words, any connected graph without simple cycles is a tree.
 *
 * Given a tree of n nodes labelled from 0 to n - 1,
 *   and an array of n - 1 edges where edges[i] = [ai, bi] indicates that
 *   there is an undirected edge between the two nodes ai and bi in the tree,
 *   you can choose any node of the tree as the root.
 *   When you select a node x as the root, the result tree has height h.
 *   Among all possible rooted trees, those with minimum height (i.e. min(h))  are called minimum height trees (MHTs).
 *
 * Return a list of all MHTs' root labels. You can return the answer in any order.
 *
 * The height of a rooted tree is the number of edges on the longest downward path between the root and a leaf.
 *
 *
 *
 * Example 1:
 *
 *
 * Input: n = 4, edges = [[1,0],[1,2],[1,3]]
 * Output: [1]
 * Explanation: As shown, the height of the tree is 1 when the root is the node with label 1 which is the only MHT.
 * Example 2:
 *
 *
 * Input: n = 6, edges = [[3,0],[3,1],[3,2],[3,4],[5,4]]
 * Output: [3,4]
 *
 *
 * Constraints:
 *
 * 1 <= n <= 2 * 104
 * edges.length == n - 1
 * 0 <= ai, bi < n
 * ai != bi
 * All the pairs (ai, bi) are distinct.
 * The given input is guaranteed to be a tree and there will be no repeated edges.
 */
public class Graph310MinimumHeightTrees {
    /**
     * Crib answer
     * Aug 2022, 2026看了答案自己写了一遍，50min
     */
    class Topology_Check_answer_2026 {
        public List<Integer> findMinHeightTrees(int n, int[][] edges) {
            if (n < 2) {
                ArrayList<Integer> answer = new ArrayList<>();
                for (int i = 0; i < n; i ++) {
                    answer.add(i);
                }
                return answer;
            }
            // Build the neighbors
            List<Set<Integer>> neighbors = new ArrayList<>();
            for (int i = 0; i < n; i ++) { // 先创建n个set
                neighbors.add(new HashSet<Integer>());
            }
            for(int i = 0; i < edges.length; i ++) {
                neighbors.get(edges[i][0]).add(edges[i][1]);
                neighbors.get(edges[i][1]).add(edges[i][0]);
            }

            // Find the outest leaves
            Set<Integer> leaves = new HashSet<>(); // 虽然本质是set但是用list免去最后的转化！
            for (int i = 0; i < n; i ++) {
                if (neighbors.get(i).size() == 1) {
                    leaves.add(i);
                }
            }

            // Trim the leaves until reaching the centroids
            int remainingNodes = n;
            while (remainingNodes > 2) {
                remainingNodes -= leaves.size(); // 不需在neighbors标记删除的node，只需要遍历即将删除的节点即可
                Set<Integer> newLeaves = new HashSet<>();

                for (Integer leaf: leaves) {
                    Iterator<Integer> it = neighbors.get(leaf).iterator();
                    Integer otherNode = it.next();
                    neighbors.get(otherNode).remove(leaf);

                    if (neighbors.get(otherNode).size() == 1) {
                        newLeaves.add(otherNode);
                    }
                }
                leaves = newLeaves;
            }
            // 下面的不需哟啊，最后一层就是new leaves这个性质要记得！！
            // List<Integer> result = new ArrayList<>();
            // for (int i = 0; i < n; i ++) {
            //     if (neighbors.get(i).size() != 1) {
            //         result.add(i);
            //     }
            // }
            return new ArrayList<>(leaves); // 我忘记了最后剩下的就是centroids
        }

        /**
         * 这个是我之前错误想法，用null set在neighbors里面标记被删了，很不划算，因为每次都要check null。
         * 其实我们只需要track new leaves就行了。因为最后一层centroids就是newLeaves
         */
        private int countSizeOfNeighbors(List<Set<Integer>> neighbors, int n) {
            int numOfRemoved = 0;
            for (int i = 0; i < n; i ++) {
                if (neighbors.get(i) == null) {
                    numOfRemoved ++;
                }
            }
            return n - numOfRemoved;
        }
    }
}
