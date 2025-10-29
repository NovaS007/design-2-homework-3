package application;

import adventurerattributes.Roles;
import adventurerattributes.Skills;
import party.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * A class containing static methods that utilize Java Streams to process lists of Guild and Adventurer objects.
 */
public class StreamingMethods {
    /**
     * Filters adventurers by a specific skill.
     *
     * @param guildList     List of Guild objects to search through.
     * @param filteredSkill The skill to filter adventurers by.
     * @return A list of Adventurer objects that possess the specified skill.
     */
    public static List<Adventurer> filterBySkill(List<Guild> guildList, Skills filteredSkill) {
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .filter(a -> a.getASkill(filteredSkill))
                .collect(Collectors.toList());
    }

    /**
     * Groups adventurers by their roles.
     *
     * @param guildList List of Guild objects to process.
     * @return A map where the keys are Roles and the values are lists of Adventurer objects with that role.
     */
    public static Map<Roles, List<Adventurer>> groupByRoles(List<Guild> guildList) {
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .collect(Collectors.groupingBy(Adventurer::getRole));
    }


    /**
     * Finds adventurers with the most skills.
     *
     * @param guildList List of Guild objects to search through.
     * @return A list of Adventurer objects that have the highest number of skills.
     */
    public static List<Adventurer> hasMostSkills(List<Guild> guildList) {
        int maxNumber = guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .mapToInt(a -> a.getAllSkills().size())
                .max()
                .orElse(0); //Prevents a NullPointerException from occurring because max may not return a value

        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .filter(adventurer -> adventurer.getAllSkills().size() == maxNumber)
                .toList();
    }

    /**
     * Groups guilds by the average age of their adventurers in descending order.
     *
     * @param guildList List of Guild objects to process.
     * @return A list of Guild objects sorted by the average age of their adventurers in descending order.
     */
    public static List<Guild> groupByAverageAge(List<Guild> guildList) {
        return guildList.stream()
                .sorted(Comparator.comparingDouble(g -> g.getAdventurers().stream()
                        .collect(Collectors.averagingDouble(Adventurer::getAge))))
                .toList().reversed();
    }

    /**
     * Counts the number of adventurers proficient in each skill.
     *
     * @param guildList List of Guild objects to process.
     * @return A map where the keys are Skills and the values are the counts of adventurers proficient in those skills.
     */
    public static Map<Skills, Long> numProficientUsersOfSkill(List<Guild> guildList) {
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .flatMap(a -> a.getAllSkills().stream())
                .collect(Collectors.groupingBy(skills -> skills, //Determines the keys
                        Collectors.counting())); //Determines value
    }

    /**
     * Increases the gold earned by adventurers who have earned less than 1000 gold by 20%.
     *
     * @param guildList List of Guild objects to process.
     * @return A list of all Adventurer objects after the gold increase.
     */
    public static List<Adventurer> bonusGoldEvent(List<Guild> guildList) {
        List<Adventurer> eligibleAdventurers = guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .filter(a -> a.getGoldEarned() < 1000)
                .map(a -> {
                    a.setGoldEarned(a.getGoldEarned() * 1.2);
                    return a;}
                )
                .toList();

        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .toList();
    }
}