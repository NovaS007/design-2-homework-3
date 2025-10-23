package party;

import java.util.List;

public class Guild {
    private String guildName;
    private List<Adventurer> adventurers;

    public Guild(String guildName, List<Adventurer> adventurers) {
        this.guildName = guildName;
        this.adventurers = adventurers;
    }

    public String getGuildName() {
        return guildName;
    }

    public List<Adventurer> getAdventurers() {
        return adventurers;
    }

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
