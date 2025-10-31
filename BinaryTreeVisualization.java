import javax.swing.*;
import java.awt.*;

// Class representing a single node in the binary tree
class Node {
    int data;       // Value of the node
    Node left;      // Left child
    Node right;     // Right child

    // Constructor to initialize a node with a given value
    public Node(int data) {
        this.data = data;
        left = right = null; // Initialize children as null
    }
}

// Class to create and visualize a binary tree
public class BinaryTreeVisualization extends JPanel {
    private final Node root; // Root node of the binary tree
    private final int nodeSize = 30; // Size of each node circle

    // Constructor that accepts the root node
    public BinaryTreeVisualization(Node root) {
        this.root = root;
    }

    // Method to paint/draw the components on the panel
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Call the superclass method
        if (root != null) { // If the tree is not empty
            // Draw the tree starting from the root, in the center of the panel
            drawTree(g, getWidth() / 2, 50, root, getWidth() / 4);
        }
    }

    // Recursive method to draw each node and its children
    private void drawTree(Graphics g, int x, int y, Node node, int horizontalGap) {
        if (node != null) {
            // Draw the current node
            g.setColor(Color.BLACK);
            g.fillOval(x - nodeSize / 2, y - nodeSize / 2, nodeSize, nodeSize); // Draw node circle
            g.setColor(Color.WHITE);
            g.drawString(Integer.toString(node.data), x - 6, y + 4); // Draw the value of the node inside the circle

            // Draw the left child and its connecting line
            if (node.left != null) {
                g.setColor(Color.BLACK);
                g.drawLine(x, y, x - horizontalGap, y + 50); // Draw line to the left child
                drawTree(g, x - horizontalGap, y + 50, node.left, horizontalGap / 2); // Draw left child node
            }

            // Draw the right child and its connecting line
            if (node.right != null) {
                g.setColor(Color.BLACK);
                g.drawLine(x, y, x + horizontalGap, y + 50); // Draw line to the right child
                drawTree(g, x + horizontalGap, y + 50, node.right, horizontalGap / 2); // Draw right child node
            }
        }
    }

    // Main method to set up the tree and display it
    public static void main(String[] args) {
        // Create the binary tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        // Create a frame to display the binary tree visualization
        JFrame frame = new JFrame("Binary Tree Visualization");
        BinaryTreeVisualization panel = new BinaryTreeVisualization(root); // Create panel with the binary tree
        frame.add(panel); // Add panel to the frame
        frame.setSize(800, 600); // Set frame size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close the application when the frame is closed
        frame.setVisible(true); // Make the frame visible
    }
}
