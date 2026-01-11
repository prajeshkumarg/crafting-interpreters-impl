package lox;

/**
 * Represents a token in the Lox language.
 * A token is a meaningful unit of source code produced by the lexical analysis phase.
 */
class Token {
    /** The type of the token (e.g., NUMBER, STRING, IDENTIFIER) */
    final TokenType type;
    
    /** The raw string from the source code that this token represents */
    final String lexeme;
    final Object literal;
    
    /** The line number in the source code where this token appears */
    final int line;

    /**
     * Constructs a new Token.
     *
     * @param type the type of the token
     * @param lexeme the raw string from the source code
     * @param literal the literal value of the token, or null if not applicable
     * @param line the line number where the token appears
     */
    Token(TokenType type, String lexeme, Object literal, int line) {
        this.type = type;
        this.lexeme = lexeme;
        this.literal = literal;
        this.line = line;
    }

    /**
     * Returns a string representation of this token.
     *
     * @return a string containing the token type, lexeme, and literal value
     */
    public String toString() {
        return type + " " + lexeme + " " + literal;
    }
}
