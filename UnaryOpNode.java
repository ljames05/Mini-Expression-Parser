public class UnaryOpNode extends ASTNode {
    Token operator;
    ASTNode expr;

    public UnaryOpNode(Token operator, ASTNode expr) {
        this.operator = operator;
        this.expr = expr;
    }
}
