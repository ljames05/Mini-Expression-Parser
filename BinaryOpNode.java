public class BinaryOpNode extends ASTNode {
    ASTNode left;
    Token operator;
    ASTNode right;

    public BinaryOpNode(ASTNode left, Token operator, ASTNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }
}