import java.util.*;

public class Lexer {
    private String input;
    private int pos = 0;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (pos < input.length()) {
            char current = input.charAt(pos);

            if (Character.isWhitespace(current)) {
                pos++;
            }

            else if (Character.isDigit(current)) {
                tokens.add(number());
            }

            else if (current == '+') {
                tokens.add(new Token(TokenType.PLUS, "+"));
                pos++;
            }

            else if (current == '-') {
                tokens.add(new Token(TokenType.MINUS, "-"));
                pos++;
            }

            else if (current == '*') {
                tokens.add(new Token(TokenType.MULTIPLY, "*"));
                pos++;
            }

            else if (current == '/') {
                tokens.add(new Token(TokenType.DIVIDE, "/"));
                pos++;
            }

            else if (current == '(') {
                tokens.add(new Token(TokenType.LPAREN, "("));
                pos++;
            }

            else if (current == ')') {
                tokens.add(new Token(TokenType.RPAREN, ")"));
                pos++;
            }

            else {
                throw new RuntimeException("Invalid character: " + current);
            }
        }

        tokens.add(new Token(TokenType.EOF, ""));
        
        return tokens;
    }

    private Token number() {
        StringBuilder result = new StringBuilder();

        while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
            result.append(input.charAt(pos));
            pos++;
        }

        return new Token(TokenType.NUMBER, result.toString());
    }
}