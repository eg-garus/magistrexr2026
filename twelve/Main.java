package twelve;

class Node {
    int value;
    Node left;
    Node rigth;
    Node parent;

    public Node(int value) {
        this.value = value;
    }
}

public class Main {

    private static int getDepth(Node node) {
        if (node == null) return -1;

        int count = 0;

        while (node.parent != null) {
            node = node.parent;
            count++;
        }
        return count;
    }
    private static Node findParentTree(Node node1, Node node2) {

        if ((node1 == null) || (node2 == null)) return null;

        int depth1 = getDepth(node1);
        int depth2 = getDepth(node2);

        if ((depth1 == -1) || (depth2 == -1)) return null;

        while (depth1 > depth2) {
            node1 = node1.parent;
            depth1--;
        }

        while (depth2 > depth1) {
            node2 = node2.parent;
            depth2--;
        }

        while (node1 != node2) {
            node1 = node1.parent;
            node2 = node2.parent;
        }
        return node1;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);

        root.left = node2;
        node2.parent = root;

        root.rigth = node3;
        node3.parent = root;

        node2.left = node4;
        node4.parent = node2;

        node2.rigth = node5;
        node5.parent = node2;

        System.out.println(findParentTree(node4,node3).value);
    }
}