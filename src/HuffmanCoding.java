
import java.util.*;

public class HuffmanCoding {

    private static class Node {
        char character;
        int frequency;

        Node left;
        Node right;

        char minCharacter;

        Node(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
            this.minCharacter = character;
        }

        Node(Node left, Node right) {
            this.character = '\0';
            this.left = left;
            this.right = right;
            this.frequency = left.frequency + right.frequency;
            this.minCharacter = (char) Math.min(
                    left.minCharacter, right.minCharacter
            );
        }

        boolean isLeaf() {
            return left == null && right == null;
        }
    }

    private Node root;
    private Map<Character, String> codes;

    public HuffmanCoding() {
        codes = new TreeMap<>();
    }

    public void compress(String message) {

        if (message == null || message.isEmpty()) {
            System.out.println("Pesan tidak boleh kosong!");
            return;
        }

        System.out.println("\n=== HUFFMAN CODING ===");

        Map<Character, Integer> frequency = new TreeMap<>();

        for (char c : message.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }

        System.out.println("\n1. FREKUENSI KARAKTER");

        for (Map.Entry<Character, Integer> entry
                : frequency.entrySet()) {

            System.out.println(
                    displayCharacter(entry.getKey())
                            + " : " + entry.getValue()
            );
        }

        PriorityQueue<Node> queue = new PriorityQueue<>(
                Comparator.comparingInt((Node n) -> n.frequency)
                        .thenComparingInt(n -> n.minCharacter)
        );

        for (Map.Entry<Character, Integer> entry
                : frequency.entrySet()) {

            queue.add(new Node(
                    entry.getKey(),
                    entry.getValue()
            ));
        }

        System.out.println("\n2. PROSES PEMBANGUNAN HUFFMAN TREE");

        while (queue.size() > 1) {

            Node left = queue.poll();
            Node right = queue.poll();

            Node parent = new Node(left, right);

            System.out.println(
                    left.frequency + " + "
                            + right.frequency + " = "
                            + parent.frequency
            );

            queue.add(parent);
        }

        root = queue.poll();

        codes.clear();

        if (root.isLeaf()) {
            codes.put(root.character, "0");
        } else {
            generateCodes(root, "");
        }

        System.out.println("\n3. KODE HUFFMAN");

        for (Map.Entry<Character, String> entry
                : codes.entrySet()) {

            System.out.println(
                    displayCharacter(entry.getKey())
                            + " = " + entry.getValue()
            );
        }

        StringBuilder encoded = new StringBuilder();

        for (char c : message.toCharArray()) {
            encoded.append(codes.get(c));
        }

        System.out.println("\n4. HASIL ENCODING");
        System.out.println("Pesan asli : " + message);
        System.out.println("Kode biner : " + encoded);

        int originalBits =
                message.getBytes(java.nio.charset.StandardCharsets.UTF_8).length * 8;

        int compressedBits = encoded.length();

        System.out.println("\n5. PERBANDINGAN UKURAN");

        System.out.println("Ukuran asli      : "
                + originalBits + " bit");

        System.out.println("Ukuran kompresi  : "
                + compressedBits + " bit");

        int savedBits = originalBits - compressedBits;

        System.out.println("Bit dihemat      : "
                + savedBits + " bit");

        if (originalBits > 0) {
            double percentage =
                    (double) savedBits / originalBits * 100;

            System.out.printf(
                    "Penghematan      : %.2f%%%n",
                    percentage
            );
        }
    }

    private void generateCodes(Node node, String code) {

        if (node == null) {
            return;
        }

        if (node.isLeaf()) {
            codes.put(node.character, code);
            return;
        }

        generateCodes(node.left, code + "0");
        generateCodes(node.right, code + "1");
    }

    private String displayCharacter(char c) {
        if (c == ' ') {
            return "[SPASI]";
        }

        if (c == '\n') {
            return "[NEWLINE]";
        }

        if (c == '\t') {
            return "[TAB]";
        }

        return String.valueOf(c);
    }
}
