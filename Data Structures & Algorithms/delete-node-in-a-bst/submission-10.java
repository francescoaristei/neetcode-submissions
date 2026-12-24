/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private TreeNode transplant(TreeNode root, TreeNode parent, TreeNode u, TreeNode v) {
        // root
        if (parent == null) {
            return v;
        } else if (u == parent.left) {
            parent.left = v;
        } else {
            parent.right = v;
        }
        return root;
    }

    private TreeNode treeMinimum(TreeNode node) {
        while (node != null && node.left != null ) {
            node = node.left;
        }
        return node;
    }


    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode node = root;
        TreeNode parent = null;

        while (node != null && node.val != key) {
            if (node.val < key) {
                parent = node;
                node = node.right;
            } else {
                parent = node;
                node = node.left;
            }
        }

        // key not present
        if (node == null) return root;

        // case 1 or 2
        if (node.left == null) {
            root = transplant(root, parent, node, node.right);
        } else if (node.right == null) {
            root = transplant(root, parent, node, node.left);
        } else { // case 3 or 4
            // successor of node
            TreeNode min = treeMinimum(node.right);
            // case 3
            if (node.right == min) {
                min.left = node.left;
                root = transplant(root, parent, node, min);
            } else {
                // case 4
                TreeNode temp = node.right;
                while (temp != null && temp.left != min) {
                    temp = temp.left;
                }
                temp.left = min.right;
                min.right = node.right;
                min.left = node.left;
                root = transplant(root, parent, node, min);
            }
        }
        return root;
    }
}