package com.craftinginterpreters.lox;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Lox {
  static boolean hadError = false;
  static boolean hadRuntimeError = false;
  
  static void error(int line, String message) {
    report(line, "", message);
  }

  static void error(Token token, String message) {
    if (token.type == TokenType.EOF) {
      report(token.line, " at end", message);
    } else {
      report(token.line, " at '" + token.lexeme + "'", message);
    }
  }

  static void runtimeError(RuntimeError error) {
    System.err.println(error.getMessage() +
        "\n[line " + error.token.line + "]");
    hadRuntimeError = true;
  }
  private static void report(int line, String where, String message)
  {
    System.err.println("[line " + line + "] Error" + where + ": " + message);
    // This is the equivalent of the print function in python
    hadError = true;

  }
  private static final Interpreter interpreter = new Interpreter();

  private static void run(String source)
  {
    Scanner scanner = new Scanner(source);
    List<Token> tokens = scanner.scanTokens();

    Parser parser = new Parser(tokens);
    Expr expression = parser.parse();

    // Stop if there was a syntax error.
    if (hadError) return;

    interpreter.interpret(expression);
  }
  private static void runFile(String path ) throws IOException
  {
    byte[] bytes = Files.readAllBytes(Paths.get(path));
    run(new String(bytes, Charset.defaultCharset()));

    if(hadError) System.exit(65); //Exit code 65 indicates a syntax error
    if(hadRuntimeError) System.exit(70); //Exit code 70 indicates a runtime error
  }

  private static void runPrompt() throws IOException
  {
    InputStreamReader input = new InputStreamReader(System.in);
    BufferedReader reader = new BufferedReader(input);
    for(;;)
    {
      System.out.print("> ");
      String line = reader.readLine();
      if(line == null) break; // EOF
      run(line);
      hadError = false;
    }
  }

  public static void main(String [] args) throws IOException{
    if(args.length > 1)
    {
      System.out.print("Usage: jlox [script]\n");
      System.exit(64); // Exit code 64 indicates a command line usage error

    }
    else if (args.length == 1)
    {
      runFile(args[0]);
    }
    else
    {
      runPrompt();
    }


  }

}
