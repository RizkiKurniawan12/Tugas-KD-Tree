public class CafeTerdekat {
    public static void main(String[] args) {

        KDTree tree = new KDTree();

        // Data cafe
        tree.root = tree.insert(tree.root, new KDNode(2, 3, "Cafe A"), 0);
        tree.insert(tree.root, new KDNode(5, 4, "Cafe B"), 0);
        tree.insert(tree.root, new KDNode(9, 6, "Cafe C"), 0);
        tree.insert(tree.root, new KDNode(4, 7, "Cafe D"), 0);
        tree.insert(tree.root, new KDNode(8, 1, "Cafe E"), 0);
        tree.insert(tree.root, new KDNode(7, 2, "Cafe F"), 0);

        // Lokasi pengguna
        int userX = 6;
        int userY = 3;

        // Cari cafe terdekat
        KDNode nearestCafe = tree.nearest(tree.root, userX, userY, 0, null);

        // Output
        System.out.println("Lokasi Pengguna : (" + userX + ", " + userY + ")");
        System.out.println("Cafe Terdekat   : " + nearestCafe.cafeName);
        System.out.println("Koordinat Cafe  : (" + nearestCafe.x + ", " + nearestCafe.y + ")");
    }
}

