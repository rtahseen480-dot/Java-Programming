package binarysearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class diameterOfTree {
    static class Node{
        int data;
        Node left,right;
         public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
 
         }    
    }
    public static int height(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        int rh=height(root.right);
        return Math.max(lh, rh)+1;

    }
    public static int diameter2(Node root){
        if(root==null){
            return 0;

        }
        int leftDiam= diameter2(root.left);
        int leftHt=height(root.left);
        int rightDiam=diameter2(root.right);
        int rightHt=height(root.right);
        int seldDiam=leftHt+rightHt+1;

       return Math.max(seldDiam,Math.max(leftDiam,rightDiam));
    
    
    }
    static class info{
        int diam;
        int ht;
        public info(int diam, int ht){
            this.diam=diam;
            this.ht=ht;
        }
    }
    // public static info diameter(Node root){
    //     if(root==null){
    //         return new info(0, 0);
    //     }
    //    info leftInfo=diameter(root.left);
    //    info rightInfo=diameter(root.right);
    //    int diam=Math.max(Math.max(leftInfo.diam,rightInfo.diam), leftInfo.ht+rightInfo.ht+1);

    //    int ht=Math.max(leftInfo.ht, rightInfo.ht)+1;
        

    //    return new info(diam, ht);
        
    // }
    public static boolean isIdentical(Node node, Node subRoot){
  
        if(node==null && subRoot==null){
            return true;
        }else if(node==null || subRoot==null || node.data!=subRoot.data){
            return false;
        }
        if (!isIdentical(node.left, subRoot.left)) {
            return false;
            
        }
        if(!isIdentical(node.right, subRoot.right)){
            return false;
        }
        return true;
    }
    public static boolean isSubTree(Node root, Node subRoot){
        if(subRoot == null){
    return true;
}

        if(root==null){
            return false;
        }
        if(root.data==subRoot.data){
            if(isIdentical(root ,subRoot)){
                return true;
            }
        }

        // boolean leftAns= isSubTree(root.left, subRoot);
        // boolean rightAns=isSubTree(root.right, subRoot);
        // return  leftAns|| rightAns;

        return isSubTree(root.left, subRoot)|| isSubTree(root.right, subRoot);
    }
    static class Info{
        Node node;
        int hd;

        public Info(Node node, int hd){
            this.node=node;
            this.hd=hd;
        
        }
    } 
    public static void topView(Node root){
        if(root == null){
    return;
}
            Queue<Info> q= new LinkedList<>();
            HashMap<Integer,Node> map= new HashMap<>();
            int min=0, max=0;

            q.add(new Info(root, 0));
            q.add(null);
            while (!q.isEmpty()) {
               Info curr=q.remove();
               if(curr==null){
                if(q.isEmpty()){
                    break;

                }else{
                        q.add(null);
                        continue;
                }
               }
               if(!map.containsKey(curr.hd)){
                map.put(curr.hd,curr.node);

               }
               if(curr.node.left!=null){
                q.add(new  Info(curr.node.left,curr.hd-1));
                min=Math.min(min, curr.hd-1);
               }
               if(curr.node.right!=null){
                q.add(new Info(curr.node.right,curr.hd+1));
                max=Math.max(max, curr.hd+1);
               }
                
            }
            for (int i =min; i <=max; i++) {
                System.out.print(map.get(i).data+" ");
                
            }
        }
    

 public static void  Klevel(Node root, int level , int k){
    if(root==null){
        return;
    }
    if(level==k){
        System.out.print(root.data+" ");
        return;
    }
    Klevel(root.left, level+1, k);
    Klevel(root.right, level+1, k);
 }

 public static boolean getPath(Node root, int n, ArrayList<Node>path){ //O(N)
    if (root==null) {
        return false;
        
    }
   
    path.add(root);
    if (root.data==n) {
        return true;
        
    }
    boolean foundLeft=getPath(root.left, n, path);

    boolean fountRight=getPath(root.right, n, path);
    if(foundLeft || fountRight){
        return true;
    }
     
    path.remove(path.size()-1);
    return false;
 }
 public static Node lca(Node root,int n1, int n2){
    ArrayList<Node>path1= new ArrayList<>();
    ArrayList<Node>path2= new ArrayList<>();
    if (!getPath(root, n1, path1) || !getPath(root, n2, path2)){
       return null;
       
    }
    // getPath(root,n1, path1);
    // getPath(root,n2,path2);
    //last comman incestor
    int i=0;
    for(; i<path1.size() && i<path2.size();i++){
        if (path1.get(i)!=path2.get(i)) {
            
        
              break;
        }

    }
    Node lca=path1.get(i-1);
    return lca;

 }
 public static Node lca2(Node root, int n1 , int n2){
    // if (root==null) {
    //     return null;
        
    // }
    if(root==null || root.data==n1 || root.data==n2){
        return root;
    }
    Node leftLca=lca2(root.left, n1, n2);
    Node rightLca= lca2(root.right, n1, n2);
    if (rightLca==null) {
        return leftLca;
        
    }
    if (leftLca==null) {
        return rightLca;
        
    }
    return root;
 }
 public static int lcaDist(Node root, int n){
    if (root==null) {
        return -1;

        
    }
    if (root.data==n) {
        return 0;
        
    }
    int leftDist=lcaDist(root.left, n);
    int rightDist=lcaDist(root.right, n);
    if (leftDist==-1 && rightDist==-1) {
        return -1;

        
    }else if(leftDist==-1){
        return rightDist+1;
    }else{
        return leftDist+1;
    }
 }

 public static int minDist(Node root, int n1, int n2){
    Node lca=lca2(root, n1, n2);
    int Dist1=lcaDist(lca,n1);
    int Dist2=lcaDist(lca,n2);
    return Dist1+Dist2;
 }
 public static int KAncester(Node root, int n, int  k){
    if (root==null) {
        return -1;
        
    }
    if (root.data==n) {
        return 0;
        
    }
    int leftDist=KAncester(root.left, n, k);
    int rightDist=KAncester(root.right, n, k);
    if (leftDist==-1 && rightDist==-1) {
        return -1;
        
    }
    int max=Math.max(leftDist, rightDist);
    if (max+1==k) {
        System.out.println(root.data);
    }
        
    return max+1;
 }
 public static int  transform(Node root){
    if (root==null) {
        return 0;
        
    }
    int  leftChild=transform(root.left);    
    int rightChild=transform(root.right);

    int data=root.data;
    int newLeft=root.left==null ? 0 : root.left.data;
    int newRight=root.right==null ? 0 : root.right.data;

    root.data=newLeft + leftChild+ newRight + rightChild;


    return data;
 }
 public static void preorder(Node root){
   if (root==null) {
    return;
    
   }
   System.out.print(root.data+" ");
   preorder(root.left);
   preorder(root.right);
        
    }
 
public static void main(String[] args) {
    Node root=new Node(1);
    root.left=new Node(2);
    root.right=new Node(3);
    root.left.left= new Node(4);
    root.left.right= new Node(5);
    root.right.left=new Node(6);
    root.right.right= new Node(7);

    // Node subRoot=new Node(2);
    // subRoot.left=new Node(4);
    // subRoot.right=new Node(5); 

    // System.out.println(isSubTree(root, subRoot));
    // topView(root);
    // int k=2;
    // Klevel(root,1, k);

    // int n1=2, n2=6;
    // System.out.println(lca(root, n1, n2).data);
    // System.out.println(lca2(root, n1, n2).data);
    // System.out.println(minDist(root, n1, n2));

    // int n=5, k=1;
    // // KAncester(root, n, k);
    // transform(root);
    // preorder(root);

   
}
}