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
    Map<Integer, Integer> hm;
    int n;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        hm = new HashMap<>();
        n = preorder.length;

        for (int i = 0; i < n; i++) hm.put(inorder[i], i);

        return func(preorder, 0, n - 1, inorder, 0, n - 1);
    }

    TreeNode func(int pre[], int pre_start, int pre_end, int in[], int in_start, int in_end) {
        if (pre_start > pre_end || in_start > in_end)
            return null;

        int curr = pre[pre_start];
        TreeNode node = new TreeNode(curr);

        int rem = hm.get(curr) - in_start;

        node.left = func(pre, pre_start + 1, pre_start + rem, in, in_start, hm.get(curr) - 1);

        node.right = func(pre, pre_start + rem + 1, pre_end, in, hm.get(curr) + 1, in_end);

        return node;
    }
}
