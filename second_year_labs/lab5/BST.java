package second_year_labs.lab5;

import java.util.ArrayList;

class BinaryNode
{
    Integer value;
    BinaryNode leftNode;
    BinaryNode rightNode;

    public BinaryNode(Integer value)
    {
        this.value = value;
        this.leftNode = null;
        this.rightNode = null;
    }

    public BinaryNode(Integer value, BinaryNode leftNode, BinaryNode rightNode) {
        this.value = value;
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public BinaryNode getLeftNode() {
        return leftNode;
    }

    public void setLeftNode(BinaryNode leftNode) {
        this.leftNode = leftNode;
    }

    public BinaryNode getRightNode() {
        return rightNode;
    }

    public void setRightNode(BinaryNode rightNode) {
        this.rightNode = rightNode;
    }
}

public class BST
{
    private BinaryNode rootNode;

    /** Constructors **/
    public BST() {
        this.rootNode = null;
    }

    public BST(BinaryNode rootNode) {
        this.rootNode = rootNode;
    }

    /** Setters & getters **/
    public BinaryNode getRootNode() {
        return rootNode;
    }

    public void setRootNode(BinaryNode rootNode) {
        this.rootNode = rootNode;
    }

    /** Given member methods **/
    public void insert(Integer x)
    {
        if (x >= 0)
            setRootNode(insert(getRootNode(), x));
    }

    // private helper method for public insert method
    private BinaryNode insert(BinaryNode rootNode, Integer x)
    {
        // if the root is null, create a new node and return it
        if (rootNode == null) {
            return new BinaryNode(x);
        }

        // if given key is less than the root node, recur for left subtree
        if (x < rootNode.getValue())
        {
            rootNode.setLeftNode(insert(rootNode.getLeftNode(), x));
        }

        // else, recur for right subtree
        else {
            // key >= root.data
            rootNode.setRightNode(insert(rootNode.getRightNode(), x));
        }

        return rootNode;
    }

    public void printTreeInorder(BinaryNode nodeToRecur)
    {
        if (nodeToRecur == null) {
            return;
        }

        printTreeInorder(nodeToRecur.getLeftNode());
        System.out.print(nodeToRecur.getValue() + " ");
        printTreeInorder(nodeToRecur.getRightNode());
    }



    // TODO: converts BST into an inorder traversed arraylist
    protected ArrayList<Integer> toInorderList(BinaryNode parent, ArrayList<Integer> list)
    {
        ArrayList<Integer> bstList = new ArrayList<>();
        return null;
    }



    // TODO: return the elements on a given level in a list
    public ArrayList<Integer> listLevel(BinaryNode parent, ArrayList<Integer> list, Integer level){

        /**
         * IMPLEMENT THIS METHOD
         */
        return null;
    }




    // TODO: checks if the BST has unique elements
    public Boolean hasUniqueElements()
    {
        /**
         * IMPLEMENT THIS METHOD
         */
        return null;
    }



    // TODO: finds minimum value in BST
    public Integer findMin()
    {
        /**
         * IMPLEMENT THIS METHOD
         */
        return Integer.MIN_VALUE;
    }





    // TODO: finds the zero-indexed depth of the BST
    public Integer findDepth(BinaryNode node)
    {
        /**
         * IMPLEMENT THIS METHOD
         */
        return Integer.MIN_VALUE;
    }
}
