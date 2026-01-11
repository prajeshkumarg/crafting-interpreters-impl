package lox;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;



public class Lox {
    static boolean hadError = false;
    
    //lox is a scripting lang -> we exec from source
    //two ways to run code (reading a file and running a REPL)

    //we take the input file and pass it on to the run function
    private static void runFile(String path) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        run(new String(bytes, Charset.defaultCharset()));
        if(hadError) System.exit(65);

    }

    //kinda like running the language interactively (REPL => Read Eval Print Loop)
    private static void runPrompt() throws IOException {
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        for(;;){
            System.out.print('>');
            String line = reader.readLine();
            if (line == null) break;
            run(line);
            hadError = false; // should run with reset
        }
    }
    //both the funcitons are a wrapper to this 
    //We run the scanner on the input and get 
    private static void run(String source){
        Scanner scanner = new Scanner(source);
        List<Token> tokens = scanner.scanTokens();

        for (Token token : tokens){
            System.out.println(token);
        }
    }

    //Error handling -> to display to user (good practice)
    //good to kepp the code that generates errors away from the one that reports it
    static void error (int line, String message){
        report(line, "", message);
    }       

    private static void report(int line, String where, String message){
        System.err.println(
            "[line "+ line +"] Error" + where + ": "+message
        );
        hadError = true;
    }



    
    public static void main(String[] args) throws IOException {
        //we start here before scanning our code (giving a basic shape to our interpreter)
        if (args.length > 1){
            System.out.println("jlox [script]");
            System.exit(64);
        } else if (args.length == 1){
            runFile(args[0]);
        } else {
            runPrompt();
        }
        
    }
}