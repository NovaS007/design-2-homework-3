package party;

import java.util.List;

/**
 * Represents a guild containing a name and a list of adventurers.
 */
public class Guild {
    private String guildName;
    private List<Adventurer> adventurers;

    /**
     * Constructs a Guild with the specified name and list of adventurers.
     *
     * @param guildName   The name of the guild.
     * @param adventurers The list of adventurers in the guild.
     */
    public Guild(String guildName, List<Adventurer> adventurers) {
        this.guildName = guildName;
        this.adventurers = adventurers;
    }

    // Getters and Setters
    /**
     * Gets the name of the guild.
     *
     * @return The name of the guild.
     */
    public String getGuildName() {
        return guildName;
    }

    /**
     * Sets the name of the guild if the provided name is not empty.
     *
     * @param guildName The new name for the guild.
     */
    public void setGuildName(String guildName) {
        if (!guildName.isEmpty())
            this.guildName = guildName;
    }

    /**
     * Gets the list of adventurers in the guild.
     *
     * @return The list of adventurers.
     */
    public List<Adventurer> getAdventurers() {
        return adventurers;
    }

    /**
     * Sets the list of adventurers in the guild.
     *
     * @param adventurers The new list of adventurers.
     */
    public void setAdventurers(List<Adventurer> adventurers) {
        this.adventurers = adventurers;
    }

    /**
     * Returns a string representation of the guild, including its name and the list of adventurers.
     *
     * @return A string representation of the guild.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(guildName);
        sb.append(": \n");
        for (Adventurer adventurer : adventurers){
            sb.append(adventurer);
            sb.append("\n");
        }
        return sb.toString();
    }
}