class KDNode {
    int x, y;          // Koordinat cafe
    String cafeName;
    KDNode left, right;

    public KDNode(int x, int y, String cafeName) {
        this.x = x;
        this.y = y;
        this.cafeName = cafeName;
        this.left = null;
        this.right = null;
    }
}

