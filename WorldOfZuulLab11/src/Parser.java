import java.util.Scanner;

/**
 * Parser reads lines from the console and builds Command objects.
 * It knows about CommandWords only to validate the first word.
 * Parsing is simple: split on whitespace, take up to two tokens.
 */
public class Parser {
    private final CommandWords commands;
    private final Scanner reader;

    public Parser(CommandWords commands) {
        this.commands = commands;
        this.reader = new Scanner(System.in);
    }

    /**
     * Read a line and convert to Command.
     * Returns a Command with commandWord == null if first word is not a valid command.
     */
    public Command getCommand() {
        System.out.print("> ");              // prompt
        String line = reader.nextLine().trim();
        if (line.isEmpty()) {
            return new Command(null, null);
        }

        String[] words = line.split("\\s+", 2);
        String word1 = words[0].toLowerCase();
        String word2 = (words.length > 1) ? words[1].trim() : null;

        if (commands.isCommand(word1)) {
            return new Command(word1, word2);
        } else {
            // unknown command (we still package secondWord so game can decide)
            return new Command(null, word2);
        }
    }

    public void close() {
        reader.close();
    }
}
