package homework.h15;

// https://leetcode.com/problems/invert-binary-tree/
// https://leetcode.com/problems/range-sum-of-bst/
public class TreeNode {
  public int val;
  public TreeNode left;
  public TreeNode right;

  public TreeNode(int val) {
    this.val = val;
  }

  public TreeNode(int val, TreeNode left, TreeNode right) {
    this.val = val;
    this.left = left;
    this.right = right;
  }
}
