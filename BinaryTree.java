
class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

public class BinaryTree {
    TreeNode root;

    // Menambahkan data
    void tambah(int data) {
        root = tambahData(root, data);
    }

    TreeNode tambahData(TreeNode root, int data) {
        if (root == null) {
            return new TreeNode(data);
        }

        if (data < root.data) {
            root.left = tambahData(root.left, data);
        } else {
            root.right = tambahData(root.right, data);
        }

        return root;
    }

    // Preorder
    void preorder(TreeNode root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Inorder
    void inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Postorder
    void postorder(TreeNode root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.tambah(50);
        tree.tambah(30);
        tree.tambah(70);
        tree.tambah(20);
        tree.tambah(40);
        tree.tambah(60);
        tree.tambah(80);

        System.out.println("Preorder:");
        tree.preorder(tree.root);

        System.out.println("\nInorder:");
        tree.inorder(tree.root);

        System.out.println("\nPostorder:");
        tree.postorder(tree.root);
    }
}
