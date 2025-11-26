import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * CommandWords holds the set of valid command words.
 * Keeping the valid commands here centralizes them (single responsibility).
 */
public class CommandWords {
    private final Set<String> validCommands = new HashSet<>();

    public CommandWords() {
        // register valid commands here
        validCommands.add("go");
        validCommands.add("look");
        validCommands.add("help");
        validCommands.add("quit");
    }

    public boolean isCommand(String aString) {
        return validCommands.contains(aString);
    }

    public String getCommandList() {
        return String.join(" ", validCommands);
    }

    public Set<String> getCommands() {
        return Collections.unmodifiableSet(validCommands);
    }
}
