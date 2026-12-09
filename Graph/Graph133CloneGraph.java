package Graph;

import java.util.*;

public class Graph133CloneGraph {
    /**
     * 自己写的，下面还可以提高：
     * 1.如果用map，与其Map<Integer, Node>,还不如<Node, Node>搞，反正是个address，少打很多.val
     * 2. 有个bug就是这个[[2,4],[1,3],[2,4],[1,3]]第三个数被重复加了两次，导致neighbors有四个。
     *    解决办法enqueue之前就要判断是否visited
     * 3. 我们的目标就是所有的都要加入visited，一旦加入了创建neighbors也省事儿了
     */
    class BFS2026 {
        public Node cloneGraph(Node node) {
            if (node == null) {
                return null;
            }
            Queue<Node> q = new LinkedList<>();
            Map<Integer, Node> nodeMap = new HashMap<>();
            Set<Integer> clonedSet = new HashSet<>(); // visited


            Node clonedRoot = new Node(node.val); // Inited the root of cloned graph
            nodeMap.put(node.val, clonedRoot);

            q.add(node);
            while (!q.isEmpty()) {
                Node curr = q.poll();
                // Find or create the new node with value only
                Node newCurr = findOrCreateNode(curr, nodeMap);
                if (clonedSet.contains(curr.val)) {
                    continue;
                }
                // Enqueue the neighbors and add them to the new node's neighbors
                for (Node currAdj: curr.neighbors) {
                    Node newCurrAdj = findOrCreateNode(currAdj, nodeMap);
                    newCurr.neighbors.add(newCurrAdj);
                    // If we already cloned the code completely, skip adding back to the queue
                    if (!clonedSet.contains(currAdj.val)) {
                        q.add(currAdj);
                    }
                }
                clonedSet.add(curr.val);
            }
            return clonedRoot;
        }
        private Node findOrCreateNode(Node orig, Map<Integer, Node> map) {
            if (map.containsKey(orig.val)) {
                return map.get(orig.val);
            } else {
                Node newCurr = new Node(orig.val);
                map.put(orig.val, newCurr);
                return newCurr;
            }
        }
    }

    /**
     * 看了答案才想起来可以这么干，自己写错的地方有：
     * 1. 一旦visited过了就不需要再次创建了，第二个if missed导致stack overflow
     * 2. for循环里面之前加了个visited的判断结果忘了写else了，导致没有visisted过的会被添加两次。
     *    但其实如果主block里里面visited已经return，for循环里也不需要判断visited了遂删除。
     */
    class DFS2026 {
        private final Map<Node, Node> visited = new HashMap<>();
        public Node cloneGraph(Node node) {
            if (node == null) {
                return null;
            }
            if (visited.containsKey(node)) {
                return visited.get(node);
            }

            Node newNode = new Node(node.val);
            visited.put(node, newNode);
            for (Node neighbor: node.neighbors) {
                newNode.neighbors.add(cloneGraph(neighbor));
            }
            return newNode;
        }
    }

    /**
     * Created by Administrator on 2017/6/30.
     * 2026看来这个方法先创建所有的node，再给所有node加neighbors十分省事儿。val和neighbor一起加入有的没创建有的创建了很麻烦。
     */
    public class LintGraph137CloneGraph {
        /**
         * 6/30/2017 自己本想把copy node和traverse放一起, 后来发现, 不build arraylist很难traverse, 需要hashset时刻防重,
         * 太麻烦了, 不如做一个arraylist用来后面traverse方便的很
         */
        public UndirectedGraphNode cloneGraph(UndirectedGraphNode node) {
            if (node == null) {
                return node;
            }
            ArrayList<UndirectedGraphNode> nodes = new ArrayList<>();
            //copy nodes 这一步其实就是为了build arraylist, 以后就不需要防重了, hash太麻烦了.
            copyNodes(nodes, node);

            //Build the link between old and new nodes 一定要分开node和neighbors的复制, 不然太乱了
            HashMap<UndirectedGraphNode, UndirectedGraphNode> link = new HashMap<>();
            for (UndirectedGraphNode crtNode : nodes) {
                UndirectedGraphNode newNode = new UndirectedGraphNode(crtNode.label);
                link.put(crtNode, newNode);
            }

            //Copy neighbors
            for (UndirectedGraphNode crtNode: nodes) {
                UndirectedGraphNode crtNewNode = link.get(crtNode);
                for (UndirectedGraphNode crtNeighbors : crtNode.neighbors) {
                    UndirectedGraphNode nextNode = link.get(crtNeighbors);
                    crtNewNode.neighbors.add(nextNode);
                }
            }
            return link.get(node);
        }
        private void copyNodes(ArrayList<UndirectedGraphNode> nodes, UndirectedGraphNode node) {
            Queue<UndirectedGraphNode> q = new LinkedList<>();
            Set<UndirectedGraphNode> hash = new HashSet<>();
            q.offer(node);
            hash.add(node);
            nodes.add(node);
            while (!q.isEmpty()) {
                UndirectedGraphNode crt = q.poll();
                for (UndirectedGraphNode n : crt.neighbors) {
                    if (!hash.contains(n)) {
                        q.offer(n);
                        hash.add(n);
                        nodes.add(n);
                    }
                }
            }
        }
    }
}
