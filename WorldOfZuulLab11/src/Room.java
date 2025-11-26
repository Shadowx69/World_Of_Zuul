import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Room represents a place in the game.
 * Each Room has a description and exits (map of direction -> neighbouring Room).
 * This class has only room-related responsibilities (single responsibility).
 */
public class Room {
    private final String description;
    private final Map<String, Room> exits; // direction -> room

    public Room(String description) {
        this.description = description;
        this.exits = new HashMap<>();
    }

    public void setExit(String direction, Room neighbor) {
        if (direction == null || neighbor == null) return;
        exits.put(direction.toLowerCase(), neighbor);
    }

    public Room getExit(String direction) {
        if (direction == null) return null;
        return exits.get(direction.toLowerCase());
    }

    public String getShortDescription() {
        return description;
    }

    public String getLongDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append("You are ").append(description).append(".\n");
        sb.append("Exits: ");
        if (exits.isEmpty()) {
            sb.append("none");
        } else {
            sb.append(String.join(" ", exits.keySet()));
        }
        return sb.toString();
    }

    public Map<String, Room> getExits() {
        return Collections.unmodifiableMap(exits);
    }
}
