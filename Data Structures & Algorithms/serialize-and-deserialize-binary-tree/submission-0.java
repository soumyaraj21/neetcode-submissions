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

public class Codec {
 StringBuilder result=new StringBuilder();
 int index=0;
   public void helper(TreeNode root,StringBuilder result){
            if(root==null){
                result.append("null,");
                return;
            }
            else{
                
        result.append(root.val).append(",");
        helper(root.left,result);
        helper(root.right,result);
            }
        }
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        result.setLength(0);
        if(root==null){
            return "null,";
        }
        helper(root,result);
        return result.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] values=data.split(",");
        index=0;
        return buildTree(values);
    }
        public TreeNode buildTree(String[] values) {
            String value=values[index];
            index++;
            if(value.equals("null")){
                return null;
            }
            int val = Integer.parseInt(value);
            TreeNode root = new TreeNode(val);
            root.left = buildTree(values);
root.right = buildTree(values);

return root;
}
}