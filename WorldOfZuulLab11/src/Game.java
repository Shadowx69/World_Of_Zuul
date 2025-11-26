/**
 * Game - main class. Sets up rooms and runs the command loop.
 *
 * Responsibilities:
 *  - Build the world (rooms and exits)
 *  - Run the game loop (read commands and execute them)
 *  - Implement command actions (go, look, help, quit)
 *
 * Note: Game delegates parsing to Parser and command validation list is in CommandWords.
 */
public class Game {
    private Room currentRoom;
    private final Parser parser;
    private final CommandWords commandWords;
    private boolean finished;

    public Game() {
        commandWords = new CommandWords();
        parser = new Parser(commandWords);
        createRooms();
        finished = false;
    }

    private void createRooms() {
        // create simple rooms
        Room outside = new Room("outside the main entrance of the university");
        Room theater = new Room("in a lecture theater");
        Room pub = new Room("in the campus pub");
        Room lab = new Room("in a computing lab");
        Room office = new Room("in the computing admin office");

        // initialize room exits (soft-coded relationships)
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);
        pub.setExit("south", lab);

        lab.setExit("north", outside);
        lab.setExit("east", pub);
        lab.setExit("west", office);

        office.setExit("east", lab);

        currentRoom = outside;   // start here
    }

    public void play() {
        printWelcome();

        while (!finished) {
            Command command = parser.getCommand();

            if (command.isUnknown()) {
                System.out.println("I don't understand that command!");
                continue;
            }

            String commandWord = command.getCommandWord();
            switch (commandWord) {
                case "help":
                    doHelp();
                    break;
                case "go":
                    doGo(command);
                    break;
                case "look":
                    doLook();
                    break;
                case "quit":
                    if (doQuit(command)) {
                        finished = true;
                    }
                    break;
                default:
                    // Should not happen because Parser validated commands, but safe guard
                    System.out.println("Unhandled command: " + commandWord);
            }
        }

        System.out.println("Thank you for playing. Goodbye.");
        parser.close();
    }

    private void printWelcome() {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(currentRoom.getLongDescription());
    }

    private void doHelp() {
        System.out.println("You can use the following commands:");
        System.out.println("  " + commandWords.getCommandList());
        System.out.println("Try: 'go east' or 'look' or 'quit'");
    }

    private void doGo(Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Go where? You need to specify a direction (e.g. 'go north').");
            return;
        }
        String direction = command.getSecondWord();
        Room nextRoom = currentRoom.getExit(direction);
        if (nextRoom == null) {
            System.out.println("There is no door in that direction!");
        } else {
            currentRoom = nextRoom;
            System.out.println(currentRoom.getLongDescription());
        }
    }

    private void doLook() {
        System.out.println(currentRoom.getLongDescription());
        // optional: list neighbor room short descriptions
        for (var entry : currentRoom.getExits().entrySet()) {
            String dir = entry.getKey();
            Room rm = entry.getValue();
            System.out.printf("To the %s: %s%n", dir, rm.getShortDescription());
        }
    }

    private boolean doQuit(Command command) {
        // if user typed just "quit" -> quit
        if (command.hasSecondWord()) {
            System.out.println("Quit what? The 'quit' command takes no arguments.");
            return false;
        } else {
            return true;
        }
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
