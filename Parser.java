import java.util.*;

public class Parser {
    private List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    private Token current() {
        return tokens.get(pos);
    }

    private void eat(TokenType type) {
        if (current().type == type) {
            pos++;
        } else {
            throw new RuntimeException("Unexpected token: " + current().value);
        }
    }

    public ASTNode parseExpression() {
        ASTNode node = parseTerm();

        while (current().type == TokenType.PLUS || current().type == TokenType.MINUS) {
            Token op = current();
            eat(op.type);

            node = new BinaryOpNode(node, op, parseTerm());
        }

        return node;
    }

    private ASTNode parseTerm() {
        ASTNode node = parseFactor();

        while (current().type == TokenType.MULTIPLY || current().type == TokenType.DIVIDE) {
            Token op = current();
            eat(op.type);

            node = new BinaryOpNode(node, op, parseFactor());
        }
        
        return node;
    }

    private ASTNode parseFactor() {
        Token token = current();

        if (token.type == TokenType.NUMBER) {
            eat(TokenType.NUMBER);
            return new NumberNode(Integer.parseInt(token.value));
        }

        if (token.type == TokenType.LPAREN) {
            eat(TokenType.LPAREN);
            ASTNode node = parseExpression();
            eat(TokenType.RPAREN);
            return node;
        }

        if (token.type == TokenType.MINUS) {
            eat(TokenType.MINUS);
            return new UnaryOpNode(token, parseFactor());
        }

        throw new RuntimeException("Syntax error at token: " + token.value);
    }
}