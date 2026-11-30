package BinaryTrees;

public class LC108_ConvertSortedArrayToBinarySearchTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // divide and conquer - O(n) time | O(log n) space
    static TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    static TreeNode build(int[] nums, int left, int right) {
        if (left > right) return null;
        int mid = (left + right + 1) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left  = build(nums, left, mid - 1);
        root.right = build(nums, mid + 1, right);
        return root;
    }

    static void print(TreeNode node, int depth) {
        if (node == null) return;
        print(node.right, depth + 1);
        System.out.println("    ".repeat(depth) + node.val);
        print(node.left, depth + 1);
    }

    void main() {
        print(sortedArrayToBST(new int[]{-10, -3, 0, 5, 9}), 0);
    }
}