public class Evaluator {
    public int evaluate(ASTNode node) {
        if (node instanceof NumberNode) {
            return ((NumberNode) node).value;
        }

        if (node instanceof UnaryOpNode) {
            UnaryOpNode u = (UnaryOpNode) node;
            return -evaluate(u.expr);
        }

        if (node instanceof BinaryOpNode) {
            BinaryOpNode b = (BinaryOpNode) node;

            int left = evaluate(b.left);
            int right = evaluate(b.right);

            switch (b.operator.type) {
                case PLUS: return left + right;
                case MINUS: return left - right;
                case MULTIPLY: return left * right;
                case DIVIDE: return left / right;

                default:
                    throw new RuntimeException("Unknown operator");
            }
        }

        throw new RuntimeException("Invalid AST");
    }
}