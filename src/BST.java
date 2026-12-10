
public class BST {

    private String[] tree;
    private static final int MAX_SIZE = 1_000_000;

    public BST() {
        tree = new String[16];
    }

    private void ensureCapacity(int index) {
        while (index >= tree.length) {
            int newSize = Math.min(tree.length * 2, MAX_SIZE + 1);
            if (newSize <= tree.length) {
                return;
            }

            String[] newTree = new String[newSize];
            System.arraycopy(tree, 0, newTree, 0, tree.length);
            tree = newTree;
        }
    }

    public boolean insert(String username) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username tidak boleh kosong.");
            return false;
        }

        username = username.trim();
        int index = 1;

        while (true) {
            if (index > MAX_SIZE) {
                System.out.println("Pohon BST mencapai batas kapasitas.");
                return false;
            }

            ensureCapacity(index);

            if (tree[index] == null) {
                tree[index] = username;
                System.out.println("Username berhasil ditambahkan.");
                System.out.println("Posisi array: " + index);
                return true;
            }

            int comparison =
                    username.compareToIgnoreCase(tree[index]);

            if (comparison == 0) {
                System.out.println("Username sudah ada dalam riwayat.");
                return false;
            } else if (comparison < 0) {
                System.out.println("Bandingkan dengan " + tree[index]
                        + " -> bergerak ke kiri.");
                index = index * 2;
            } else {
                System.out.println("Bandingkan dengan " + tree[index]
                        + " -> bergerak ke kanan.");
                index = index * 2 + 1;
            }
        }
    }

    public boolean search(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        int index = 1;

        while (index < tree.length && tree[index] != null) {
            System.out.println("Memeriksa indeks " + index
                    + " : " + tree[index]);

            int comparison =
                    username.compareToIgnoreCase(tree[index]);

            if (comparison == 0) {
                System.out.println("Username ditemukan!");
                return true;
            } else if (comparison < 0) {
                index = index * 2;
            } else {
                index = index * 2 + 1;
            }
        }

        System.out.println("Username tidak ditemukan.");
        return false;
    }

    public void inOrder() {
        if (tree[1] == null) {
            System.out.println("Riwayat pencarian masih kosong.");
            return;
        }

        System.out.println("Riwayat pencarian (In-Order):");
        inOrderTraversal(1);
        System.out.println();
    }

    private void inOrderTraversal(int index) {
        if (index >= tree.length || tree[index] == null) {
            return;
        }

        inOrderTraversal(index * 2);

        System.out.print(tree[index] + " ");

        inOrderTraversal(index * 2 + 1);
    }

    public void displayTree() {
        System.out.println("\n=== STRUKTUR BST ===");

        boolean found = false;

        for (int i = 1; i < tree.length; i++) {
            if (tree[i] != null) {
                System.out.println(
                        "Indeks " + i + " : " + tree[i]
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("BST masih kosong.");
        }
    }
}
