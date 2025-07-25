package com.craftinginterpreters.lox;
public class Token {
  final TokenType type;
  final String lexeme;
  final Object literal;
  final int line;
  // TokenType can be explained with the enums in the other file
  //The lexeme is the actual text of the taken object
  //Object literal is the value of the token
  //The line is the line number of the token in the source code
  
  Token(TokenType type, String lexeme, Object literal,int line)
  {
    this.type = type;
    this.lexeme = lexeme;
    this.literal = literal;
    this.line = line;
  }
  public String toString()
  {
    return type + " " + lexeme + " " + literal;
  }



}
