class KDTree {
    KDNode root;

    // Insert node ke K-D Tree
    public KDNode insert(KDNode root, KDNode node, int depth) {
        if (root == null) {
            return node;
        }

        int axis = depth % 2;

        if (axis == 0) { // Bandingkan X
            if (node.x < root.x)
                root.left = insert(root.left, node, depth + 1);
            else
                root.right = insert(root.right, node, depth + 1);
        } else { // Bandingkan Y
            if (node.y < root.y)
                root.left = insert(root.left, node, depth + 1);
            else
                root.right = insert(root.right, node, depth + 1);
        }

        return root;
    }

    // Hitung jarak Euclidean
    public double distance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    // Nearest Neighbor Search
    public KDNode nearest(KDNode root, int x, int y, int depth, KDNode best) {
        if (root == null) {
            return best;
        }

        double d = distance(root.x, root.y, x, y);
        double bestDist = (best == null) ? Double.MAX_VALUE
                : distance(best.x, best.y, x, y);

        if (d < bestDist) {
            best = root;
        }

        int axis = depth % 2;
        KDNode nextBranch;
        KDNode otherBranch;

        if ((axis == 0 && x < root.x) || (axis == 1 && y < root.y)) {
            nextBranch = root.left;
            otherBranch = root.right;
        } else {
            nextBranch = root.right;
            otherBranch = root.left;
        }

        best = nearest(nextBranch, x, y, depth + 1, best);

        if ((axis == 0 && Math.abs(x - root.x) < bestDist) ||
            (axis == 1 && Math.abs(y - root.y) < bestDist)) {
            best = nearest(otherBranch, x, y, depth + 1, best);
        }

        return best;
    }
}

