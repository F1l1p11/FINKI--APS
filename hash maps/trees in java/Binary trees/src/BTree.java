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
            System.out.print(n.info.toString() + " ");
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
            System.out.print(n.info.toString() + " ");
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
            System.out.print(n.info.toString() + " ");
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
            System.out.print(p.info.toString() + " ");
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

        if ((node.left == null) && (node.right == null))
            return 0;

        return insideNodesR(node.left) + insideNodesR(node.right) + 1;
    }

    public int insideNodes() {
        return insideNodesR(root);
    }

    int leavesR(BNode<E> node) {
        if (node != null) {
            if ((node.left == null) && (node.right == null))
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
        if ((node.left == null) && (node.right == null))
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

    int internalNodesSubtree(BNode<String> node) {
        return internalNodesR(node);
    }

    int internalNodesR(BNode<String> node) {
        if (node == null)
            return 0;

        // leaf → contributes 0
        if (node.left == null && node.right == null)
            return 0;

        // node is internal → contributes 1
        return 1 + internalNodesR(node.left) + internalNodesR(node.right);
    }

    int nodeWithTwoChildNodes(BNode<String> node) {
        return countFullNodesR(node);
    }

    int countFullNodesR(BNode<String> node) {
        if (node == null)
            return 0;

        int count = 0;

        // node has exactly 2 children
        if (node.left != null && node.right != null)
            count = 1;

        return count + countFullNodesR(node.left) + countFullNodesR(node.right);
    }

    int maxDept(BNode<String> node) {
        if (node == null)
            return 1;  // so a leaf returns depth 0
        if (node.left == null && node.right == null)
            return 1;

        return 1 + Math.max(maxDept(node.left), maxDept(node.right));
    }

    int subtreeDegreeSum(BNode<String> node) {
        if (node == null)
            return 0;

        int degree = 0;
        if (node.left != null) degree++;
        if (node.right != null) degree++;

        return degree + subtreeDegreeSum(node.left) + subtreeDegreeSum(node.right);
    }

    int problemSecond(BNode<String> node) {
        //how many leafs in the subtree of the given node
        if (node == null) {
            return 0;
        }

        if (node.right == null && node.left == null) {
            return 0;
        }

        return 1 + problemSecond(node.left) + problemSecond(node.right);
    }

    int problemThird(BNode<String> node) {
        //how many nodes with exactly 2 kids are in the subtree of the given node
        if (node == null) {
            return 0;
        }

        if (node.left != null && node.right != null) {
            return 1 + problemThird(node.left) + problemThird(node.right);
        }

        return problemThird(node.left) + problemThird(node.right);
    }

    int problemFourth(BNode<String> node) {
        //what is the max depth of the subtree of the given node
        if (node == null) {
            return 1;
        }

        if (node.left == null && node.right == null) {
            return 1;
        }

        return 1 + Math.max(problemFourth(node.left), problemFourth(node.right));
    }

    int problemFifth(BNode<String> node) {
        //what is the sum of degrees of the subtree of the given node
        if (node == null) {
            return 0;
        }
        int degree = 0;
        if (node.left != null) {
            degree++;
        }
        if (node.right != null) {
            degree++;
        }

        return degree + problemFifth(node.left) + problemFifth(node.right);
    }

    int problemSixth(BNode<Integer> node, int value, int counter) {
        //on what depth if the node with element value located at in the tree
        if (node == null) {
            return -1;
        }
        if (node.info == value) {
            return counter;
        }
        if (node.info > value) {
            return problemSixth(node.left, value, counter + 1);
        }
        return problemSixth(node.right, value, counter + 1);
    }

    BNode<Integer> problemSixthInsert(BNode<Integer> node, int value) {
        //method for inserting values so the smaller is on the left node and the bigger is on the right node
        if (node == null) {
            return new BNode<>(value);
        }
        if (node.info > value) {
            node.left = problemSixthInsert(node.left, value);
        }
        if (node.info < value) {
            node.right = problemSixthInsert(node.right, value);
        }
        return node;
    }

    int problemSeventh(BNode<Integer> node, int value) {
        //how many elements on the tree are smaller than value
        if (node == null) {
            return 0;
        }

        int counter = 0;

        if (node.info < value) {
            counter++;
        }
        counter += problemSeventh(node.left, value);
        counter += problemSeventh(node.right, value);

        return counter;
    }

    int problemEighth(BNode<Integer> node, int value) {
        //how many elements are bigger than value in the tree
        if (node == null) {
            return 0;
        }
        int counter = 0;

        if (node.info > value) {
            counter++;
        }

        counter += problemEighth(node.left, value);
        counter += problemEighth(node.right, value);

        return counter;
    }

    BNode<E> find(BNode<E> node, String value, BNode<E> correct) {
        if (node == null)
            return correct;

        if (node.info.equals(value)) {
            correct = node;
        }

        // IMPORTANT: store returned values!
        correct = find(node.left, value, correct);
        correct = find(node.right, value, correct);

        return correct;
    }

    BNode<Integer> insertBST(BNode<Integer> node, int value) {
        if (node == null) {
            return new BNode<>(value);
        }

        if (node.info > value) {
            node.left = insertBST(node.left, value);
        }
        if (node.info < value) {
            node.right = insertBST(node.right, value);
        }
        return node;
    }

    public void printTreeWithIndent(BNode<E> node, int level) {
        if (node == null) return;

        printTreeWithIndent(node.left, level + 1);

        for (int i = 0; i < level; i++) {
            System.out.print("   ");
        }
        System.out.println(node.info);

        printTreeWithIndent(node.right, level + 1);
    }

    public void transformTree() {
        int[] sum = new int[1];
        transformInOrder(root, sum);
    }

    @SuppressWarnings("unchecked")
    private void transformInOrder(BNode<E> node, int[] sum) {
        if (node == null) return;

        transformInOrder(node.left, sum);

        sum[0] += (Integer) node.info;
        node.info = (E) (Integer) sum[0];

        transformInOrder(node.right, sum);
    }
}