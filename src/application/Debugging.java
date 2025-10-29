package application;

import static application.StreamingMethods.*;
import adventurerattributes.*;
import party.*;
import java.util.*;

/**
 * Debugging class to test and showcase the functionality of the StreamingMethods class.
 */
public class Debugging {
    /**
     * Main method to run the debugging tests.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        //Creating an empty list of guilds to hold our test guilds
        ArrayList<Guild> guilds = new ArrayList<>();

        //Creating adventurers for testing
        Adventurer adventurer1 = new Adventurer("Bob", 320, Roles.WARRIOR, 500,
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

        //Creating guilds for testing
        Guild guild1 = new Guild("Guild One",
                List.of(adventurer1,
                        adventurer2,
                        adventurer3));
        guilds.add(guild1);

        Guild guild2 = new Guild("Guild Two",
                List.of(adventurer4,
                        adventurer5,
                        adventurer6,
                        adventurer7));
        guilds.add(guild2);


        // Testing the streaming methods
        // Each section is separated by a line of dashes for clarity
        System.out.println("The following adventurers have the skill of healing: ");
        List<Adventurer> filteredByHealing = filterBySkill(guilds, Skills.HEALING);
        for (Adventurer a : filteredByHealing)
            System.out.println("- " + a.getName());
        System.out.println("---------------");


        Map<Roles, List<Adventurer>> groupedRoles = groupByRoles(guilds);
        groupedRoles.forEach((role, adventurer) -> {
            System.out.println("The following adventurers have the role " + role + ":");
            adventurer.forEach(a -> System.out.println("- " + a.getName()));
        });
        System.out.println("---------------");


        List<Adventurer> mostSkills = hasMostSkills(guilds);
        if(mostSkills.size() > 1) {
            System.out.println("The most number of skills learned is shared between "
                    + mostSkills.size()
                    + " adventurers at "
                    + mostSkills.getFirst().getAllSkills().size()
                    + "skills learned! \n These adventurers are:");
            for (Adventurer a : mostSkills)
                System.out.println("- " + a.getName());
        }

        else if (mostSkills.isEmpty()){
            System.out.println("There are no adventurers in the provided guild.");
        }

        else{
            System.out.println(mostSkills.getFirst().getName() + " has the most number of skills learned at "
                    + mostSkills.getFirst().getAllSkills().size()
                    + " skills learned!");
        }
        System.out.println("---------------");


        Map<Skills, Long> skillUserCounted = numProficientUsersOfSkill(guilds);
        skillUserCounted.forEach((skill, count) -> {
            if (count > 1)
                System.out.println(skill + " has " + count + " users!");
            else
                System.out.println(skill + " has " + count + " user!");
                }
        );
        System.out.println("---------------");


        List<Guild> averagedAge = groupByAverageAge(guilds);
        System.out.println("Here is every guild sorted by oldest average age to youngest average age:");
        averagedAge.forEach(guild -> System.out.println(guild.getGuildName()));
        System.out.println("---------------");


        List <Adventurer> adventurersAfterEvent = bonusGoldEvent(guilds);
        adventurersAfterEvent.forEach(a -> System.out.println(a.getName() + " has "
                + a.getGoldEarned() + " gold now after the event."));
        System.out.println("---------------");
    }
}