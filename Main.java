import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String input = kb.nextLine();

        // String input = "(3 + 2) * 5 - 1";

        System.out.println("\nExpression: " + input);

        Lexer lexer = new Lexer(input);
        List<Token> tokens = lexer.tokenize();

        System.out.println("\nTokens: " + tokens);

        try {
            Parser parser = new Parser(tokens);
            ASTNode tree = parser.parseExpression();

            System.out.println("\nParse Tree:");
            TreePrinter.print(tree);

            Evaluator evaluator = new Evaluator();
            int result = evaluator.evaluate(tree);

            System.out.println("\nEvaluation Result: " + result);

        }

        catch (Exception e) {
            System.out.println("\nParse error: " + e.getMessage());
        }
    }
}