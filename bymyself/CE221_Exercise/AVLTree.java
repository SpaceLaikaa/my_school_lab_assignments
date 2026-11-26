package bymyself.CE221_Exercise;

public class AVLTree<T extends Comparable<T>> {

    private static class BinaryNode<T> {
        T element;
        BinaryNode<T> left;
        BinaryNode<T> right;

        BinaryNode(T element) {
            this.element = element;
            this.left = null;
            this.right = null;
        }
    }

    private boolean contains(T x, BinaryNode<T> t){
        if(t == null){
            return false;
        }

        int compare = x.compareTo(t.element);

        if (compare < 0){
            return contains(x, t.left);
        } else if (compare > 0) { // continue going right
            return  contains(x, t.right);
        } else {return true;} //found
    }

    private BinaryNode<T> findMax(BinaryNode<T> t){
      if (t == null){
          return null;
      }

      if (t.right != null){
          t.right.element.equals(t);
      }
      return t;


//      int compare = t.right.element.compareTo(t.element);
//
//      if(compare < 0)
    }
}

