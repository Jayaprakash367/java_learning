
import java.util.LinkedList;
import java.util.Queue;

// INorder traversal.....
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int d) {
        data = d;
        left = null;
        right = null;
    }
}

class BinaryTree {
    TreeNode root = null;

    void insert(int d) {
        TreeNode new_node = new TreeNode(d);

        if (root == null) {
            root = new_node;
            return;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode temp = q.poll();

            if (temp.left == null) {
                temp.left = new_node;
                return;
            } else {
                q.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = new_node;
                return;
            } else {
                q.add(temp.right);
            }
        }
    }

    void inorder(TreeNode node) {
        if (node == null) {
            return;
        }

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }
}

public class trees {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();

        bt.insert(1);
        bt.insert(2);
        bt.insert(3);
        bt.insert(4);
        bt.insert(5);

        System.out.print("Inorder: ");
        bt.inorder(bt.root);
    }
}
