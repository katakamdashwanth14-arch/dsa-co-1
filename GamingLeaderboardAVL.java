class AVLNode {
    int score;
    int height;
    AVLNode left, right;

    AVLNode(int score) {
        this.score = score;
        this.height = 1;
    }
}

public class GamingLeaderboardAVL {

    AVLNode root;

    // Get height
    int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    // Maximum of two numbers
    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Right Rotation (LL Case)
    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left Rotation (RR Case)
    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Get Balance Factor
    int getBalance(AVLNode node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    // Insert Score
    AVLNode insert(AVLNode node, int score) {

        if (node == null)
            return new AVLNode(score);

        if (score < node.score)
            node.left = insert(node.left, score);
        else if (score > node.score)
            node.right = insert(node.right, score);
        else
            return node;

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && score < node.left.score)
            return rightRotate(node);

        // RR Rotation
        if (balance < -1 && score > node.right.score)
            return leftRotate(node);

        // LR Rotation
        if (balance > 1 && score > node.left.score) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Rotation
        if (balance < -1 && score < node.right.score) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Inorder Traversal
    void inorder(AVLNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.score + " ");
            inorder(node.right);
        }
    }

    // Display Top Scores (Reverse Inorder)
    int count = 0;

    void topScores(AVLNode node, int limit) {
        if (node == null || count >= limit)
            return;

        topScores(node.right, limit);

        if (count < limit) {
            System.out.print(node.score + " ");
            count++;
        }

        topScores(node.left, limit);
    }

    // Height in Edges
    int treeHeightEdges(AVLNode node) {
        if (node == null)
            return -1;

        return Math.max(treeHeightEdges(node.left),
                treeHeightEdges(node.right)) + 1;
    }

    public static void main(String[] args) {

        GamingLeaderboardAVL leaderboard = new GamingLeaderboardAVL();

        int scores[] = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45};

        for (int score : scores) {
            leaderboard.root = leaderboard.insert(leaderboard.root, score);
        }

        System.out.println("Inorder Traversal:");
        leaderboard.inorder(leaderboard.root);

        System.out.println("\n\nTop 5 Scores:");
        leaderboard.count = 0;
        leaderboard.topScores(leaderboard.root, 5);

        System.out.println("\n\nHeight of AVL Tree: "
                + leaderboard.treeHeightEdges(leaderboard.root)
                + " edges");
    }
}