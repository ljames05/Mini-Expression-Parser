public class TreePrinter {
    public static void print(ASTNode root) {
        printRecursive(root, "", true);
    }

    private static void printRecursive(ASTNode node, String prefix, boolean isTail) {
        if (node == null) return;

        if (node instanceof UnaryOpNode && ((UnaryOpNode) node).expr instanceof NumberNode) {
            UnaryOpNode u = (UnaryOpNode) node;
            NumberNode n = (NumberNode) u.expr;

            System.out.println(prefix + (isTail ? "└── " : "├── ") + u.operator.value + n.value);
        } 

        else if (node instanceof UnaryOpNode) {
            UnaryOpNode u = (UnaryOpNode) node;
            
            System.out.println(prefix + (isTail ? "└── " : "├── ") + u.operator.value);
            
            printRecursive(u.expr, prefix + (isTail ? "    " : "│   "), true);
        }

        else if (node instanceof BinaryOpNode) {
            BinaryOpNode b = (BinaryOpNode) node;
            
            System.out.println(prefix + (isTail ? "└── " : "├── ") + b.operator.value);
            
            printRecursive(b.left, prefix + (isTail ? "    " : "│   "), false);
            printRecursive(b.right, prefix + (isTail ? "    " : "│   "), true);
        }

        else if (node instanceof NumberNode) {
            System.out.println(prefix + (isTail ? "└── " : "├── ") + ((NumberNode) node).value);
        }
    }
}