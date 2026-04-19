public class BTree<E> {

    public BNode<E> root;

    public BTree() {
        root = null;
    }

    public BTree(E info) {
        root = new BNode<E>(info);
    }

    public void makeRoot(E elem) {
        root = new BNode<E>(elem);
    }

    public BNode<E> addChild(BNode<E> node, int where, E elem) {

        BNode<E> tmp = new BNode<E>(elem, node);

        if (where == BNode.LEFT) {
            if (node.left != null)  // veke postoi element
                return null;
            node.left = tmp;
        } else {
            if (node.right != null) // veke postoi element
                return null;
            node.right = tmp;
        }

        return tmp;
    }

    public void inorder() {
        System.out.print("INORDER: ");
        inorderR(root);
        System.out.println();
    }

    public void inorderR(BNode<E> n) {
        if (n != null) {
            inorderR(n.left);
            System.out.print(n.info.toString()+" ");
            inorderR(n.right);
        }
    }

    public void preorder() {
        System.out.print("PREORDER: ");
        preorderR(root);
        System.out.println();
    }

    public void preorderR(BNode<E> n) {
        if (n != null) {
            System.out.print(n.info.toString()+" ");
            preorderR(n.left);
            preorderR(n.right);
        }
    }

    public void postorder() {
        System.out.print("POSTORDER: ");
        postorderR(root);
        System.out.println();
    }

    public void postorderR(BNode<E> n) {
        if (n != null) {
            postorderR(n.left);
            postorderR(n.right);
            System.out.print(n.info.toString()+" ");
        }
    }

    public void inorderNonRecursive() {
        ArrayStack<BNode<E>> s = new ArrayStack<BNode<E>>(100);
        BNode<E> p = root;
        System.out.print("INORDER (nonrecursive): ");

        while (true) {
            // pridvizuvanje do kraj vo leva nasoka pri sto site koreni
            // na potstebla se dodavaat vo magacin za podocnezna obrabotka
            while (p != null) {
                s.push(p);
                p = p.left;
            }

            // ako magacinot e prazen znaci deka stebloto e celosno izminato
            if (s.isEmpty())
                break;

            p = s.peek();
            // pecatenje (obrabotka) na jazelot na vrvot od magacinot
            System.out.print(p.info.toString()+" ");
            // brisenje na obraboteniot jazel od magacinot
            s.pop();
            // pridvizuvanje vo desno od obraboteniot jazel i povtoruvanje na
            // postapkata za desnoto potsteblo na jazelot
            p = p.right;

        }
        System.out.println();

    }

    int insideNodesR(BNode<E> node) {
        if (node == null)
            return 0;

        if ((node.left == null)&&(node.right == null))
            return 0;

        return insideNodesR(node.left) + insideNodesR(node.right) + 1;
    }

    public int insideNodes() {
        return insideNodesR(root);
    }

    int leavesR(BNode<E> node) {
        if (node != null) {
            if ((node.left == null)&&(node.right == null))
                return 1;
            else
                return (leavesR(node.left) + leavesR(node.right));
        } else {
            return 0;
        }
    }

    public int leaves() {
        return leavesR(root);
    }

    int depthR(BNode<E> node) {
        if (node == null)
            return 0;
        if ((node.left == null)&&(node.right == null))
            return 0;
        return (1 + Math.max(depthR(node.left), depthR(node.right)));
    }

    public int depth() {
        return depthR(root);
    }

    void mirrorR(BNode<E> node) {
        BNode<E> tmp;

        if (node == null)
            return;

        // simetricno preslikuvanje na levoto i desnoto potsteblo
        mirrorR(node.left);
        mirrorR(node.right);

        // smena na ulogite na pokazuvacite na momentalniot jazel
        tmp = node.left;
        node.left = node.right;
        node.right = tmp;

    }

    public void mirror() {
        mirrorR(root);
    }

    BNode<E> find(BNode<E> node, String value, BNode<E> correct) {
        if (node == null) {
            return correct;
        }

        if (node.info.equals(value)) {
            correct = node;
        }

        correct = find(node.left,value,correct);
        correct = find(node.right,value,correct);

        return correct;
    }

    BNode<Integer> ffind(BNode<Integer> node, int value, BNode<Integer> correct) {
        if (node == null) {
            return correct;
        }

        if (node.info == value) {
            correct = node;
        }

        correct = ffind(node.left,value,correct);
        correct = ffind(node.right,value,correct);

        return correct;
    }

    int secondProblem (BNode<E> node) {
        if (node == null) {
            return 0;
        }
        int counter = 0;
        if (node.left != null || node.right != null) {
            counter ++;
        }

        counter += secondProblem(node.left);
        counter += secondProblem(node.right);
        return counter;
    }

    int thirdProblem (BNode<E> node) {
        if (node == null) {
            return 0;
        }
        int count = 0;
        if (node.left != null && node.right != null) {
            count++;
        }

        count +=  thirdProblem(node.left);
        count += thirdProblem(node.right);

        return count;
    }

    int fourthProblem (BNode<E> node) {
        if (node == null) {
            return 1;
        }

        int count = 0;

        if (node.left != null || node.right != null) {
            count++;
        }

        count += Math.max(fourthProblem(node.left), fourthProblem(node.right));

        return count;
    }
    int fifthProblem (BNode<E> node) {
        if (node == null) {
            return 0;
        }
        int count = 0;

        if (node.left != null) {
            count++;
        }
        if (node.right != null) {
            count++;
        }

        count += fifthProblem(node.left);
        count += fifthProblem(node.right);

        return count;
    }
    int maxSum;

    int compute(BNode<Integer> root) {
        maxSum = Integer.MIN_VALUE; // reset before calculation
        computeSubtree(root);
        return maxSum;
    }

    // returns sum of full nodes in this subtree
    private int computeSubtree(BNode<Integer> node) {
        if (node == null) return 0;

        int leftSum = computeSubtree(node.left);
        int rightSum = computeSubtree(node.right);

        int currentSum = leftSum + rightSum;

        if (node.left != null && node.right != null) {
            currentSum += node.info;
        }

        maxSum = Math.max(maxSum, currentSum);

        return currentSum;
    }
}
