package lox;

/**
 * Represents the types of tokens recognized by the Lox lexer.
 * Tokens are the basic building blocks of the Lox language syntax.
 * 
 * An enum (enumeration) is a special Java type that defines a fixed set of constants.
 * Used here to create a type-safe list of all possible token types in Lox.
 * Usage: TokenType type = TokenType.LEFT_PAREN; // assigns a specific token type
 */
enum TokenType {
    // Single-character tokens.
    LEFT_PAREN, RIGHT_PAREN, LEFT_BRACE, RIGHT_BRACE,
    COMMA, DOT, MINUS, PLUS, SEMICOLON, SLASH, STAR,

    // One or two character tokens.
    BANG, BANG_EQUAL,
    EQUAL, EQUAL_EQUAL,
    GREATER, GREATER_EQUAL,
    LESS, LESS_EQUAL,

    // Literals.
    IDENTIFIER, STRING, NUMBER,

    // Keywords.
    AND, CLASS, ELSE, FALSE, FUN, FOR, IF, NIL, OR,
    PRINT, RETURN, SUPER, THIS, TRUE, VAR, WHILE,

    EOF
}
