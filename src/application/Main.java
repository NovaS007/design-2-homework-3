package application;

import static application.StreamingMethods.*;

import adventurerattributes.Roles;
import adventurerattributes.Skills;

import party.Adventurer;
import party.Guild;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Adventurer adventurer1 = new Adventurer("Bob", 32, Roles.WARRIOR, 500,
                List.of(Skills.SWORDSMANSHIP,
                        Skills.BLACKSMITHING,
                        Skills.NECROMANCY));

        Adventurer adventurer2 = new Adventurer("Joe", 20, Roles.WIZARD, 320,
                List.of(Skills.HEALING,
                        Skills.NECROMANCY,
                        Skills.MEMECRAFTING,
                        Skills.RUNECRAFTING));

        Adventurer adventurer3 = new Adventurer("Locus", 16, Roles.ROGUE, 90,
                List.of(Skills.STEALTH,
                        Skills.STEALTH,
                        Skills.HORSEMANSHIP,
                        Skills.ARCHERY,
                        Skills.RUNECRAFTING));

        Adventurer adventurer4 = new Adventurer("Sophia", 23, Roles.WIZARD, 103,
                List.of(Skills.HEALING));

        Adventurer adventurer5 = new Adventurer("Valentina", 34, Roles.WARRIOR, 120,
                List.of(Skills.BLACKSMITHING,
                        Skills.ARCHERY,
                        Skills.HORSEMANSHIP));

        Adventurer adventurer6 = new Adventurer("Charles", 40, Roles.WARRIOR, 84,
                List.of(Skills.SWORDSMANSHIP,
                        Skills.RUNECRAFTING));

        Adventurer adventurer7 = new Adventurer("Destiny", 17, Roles.ROGUE, 2000,
                List.of(Skills.STEALTH,
                        Skills.THIEVERY,
                        Skills.ARCHERY));

        ArrayList<Guild> guilds = new ArrayList<>();

        Guild guild1 = new Guild("Guild One",
                List.of(adventurer1,
                        adventurer2,
                        adventurer3));

        Guild guild2 = new Guild("Guild Two",
                List.of(adventurer4,
                        adventurer5,
                        adventurer6,
                        adventurer7));

        guilds.add(guild1);
        guilds.add(guild2);

        System.out.println(filterSkill(guilds, Skills.HEALING) + "\n");
        System.out.println(groupedRoles(guilds) + "\n");
        System.out.println(hasMostSkills(guilds) + "\n");
        System.out.println(numProficient(guilds) + "\n");
        System.out.println(averageAge(guilds) + "\n");
        System.out.println(bonusGoldEvent(guilds));
    }
}
