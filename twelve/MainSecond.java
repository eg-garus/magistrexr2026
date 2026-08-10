package twelve;

import java.util.HashSet;

class Node {
    int value;
    Node left;
    Node right;
    Node parent;
    public Node(int value) {
        this.value = value;
    }
}

public class MainSecond {

    private static Node findNodeTree(Node node1, Node node2) {
        if ((node1 == null) || (node2 == null)) return null;

        HashSet <Node> visitors = new HashSet<>();

        while (node1 != null) {
            visitors.add(node1);
            node1 = node1.parent;
        }

        while (node2 != null) {
            if (visitors.contains(node2)) {
                return node2;
            }
            node2 = node2.parent;
        }
        return null;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);

        root.left = node2;
        node2.parent = root;

        root.right = node3;
        node3.parent = root;

        node2.left = node4;
        node4.parent = node2;

        node2.right = node5;
        node5.parent = node2;

        System.out.println(findNodeTree(node5, node2).value);
    }
}
