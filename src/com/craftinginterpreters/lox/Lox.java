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
  static void error(int line, String message)
  {
    report(line, "", message);

  }
  private static void report(int line, String where, String message)
  {
    System.err.println("[line " + line + "] Error" + where + ": " + message);
    // This is the equivalent of the print function in python
    hadError = true;

  }
  private static void run(String source)
  {
    //my interpretation of what is going on here:
    //First the array thing takes a bytes thing or what ever, reads it from
    //the file this is the equivalent of open file in python;
    //Then these bytes are turned into a string with the new String(blah blha)
    //This new string is then passed into the run function
    //The run function itself takes a scanner uses the new Scanner function
    // which is prolly built somewhere else and then parses and prints
    //each of the indivual tokens hence the for loop

    Scanner scanner = new Scanner(source);
    List<Token> tokens = scanner.scanTokens();

    for(Token token: tokens)
    {
      System.out.print(token);
    }
  }
  private static void runFile(String path ) throws IOException
  {
    byte[] bytes = Files.readAllBytes(Path.get(path));
    run(new String(bytes, Charset.defaultCharset()));

    if(hadError)
    {
      System.exit(65); //Exit code 65 indicates a runtime error

    }

    // What does this do?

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
