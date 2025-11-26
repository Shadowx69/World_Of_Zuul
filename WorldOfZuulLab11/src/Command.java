/**
 * Command - simple value object representing a user command.
 * It stores the first word (commandWord) and optional second word (target).
 * Examples:
 *   "go north" -> commandWord="go", secondWord="north"
 *   "help"     -> commandWord="help", secondWord=null
 */
public class Command {
    private final String commandWord;
    private final String secondWord;

    public Command(String commandWord, String secondWord) {
        this.commandWord = commandWord;
        this.secondWord = secondWord;
    }

    public String getCommandWord() { return commandWord; }
    public String getSecondWord() { return secondWord; }

    public boolean isUnknown() {
        return commandWord == null;
    }

    public boolean hasSecondWord() {
        return secondWord != null;
    }
}
