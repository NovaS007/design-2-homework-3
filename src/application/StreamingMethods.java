package application;

import adventurerattributes.Roles;
import adventurerattributes.Skills;
import party.Adventurer;
import party.Guild;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamingMethods {
    public static List<Adventurer> filterSkill(List<Guild> guildList, Skills filteredSkill) {
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .filter(a -> a.getASkill(filteredSkill))
                .collect(Collectors.toList());
    }

    public static Map<Roles, List<Adventurer>> groupedRoles(List<Guild> guildList) {
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .collect(Collectors.groupingBy(Adventurer::getRole));
    }

    public static Optional<Adventurer> hasMostSkills(List<Guild> guildList) {
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .max(Comparator.comparingInt(a -> a.getAllSkills().size()));
    }

    public static Map<String, Double> averageAge(List<Guild> guildList) {
        return guildList.stream()
                .collect(Collectors.toMap(
                        Guild::getGuildName,
                        g -> g.getAdventurers().stream().
                                collect(Collectors.averagingDouble(Adventurer::getAge))));

    }

    public static Map<Skills, Integer> numProficient(List<Guild> guildList) {
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .flatMap(a -> a.getAllSkills().stream())
                .collect(Collectors.toMap(
                        skills -> skills,
                        skill -> 1,
                        Integer::sum
                ));
    }

    public static List<Adventurer> bonusGoldEvent(List<Guild> guildList) {
        Map<Boolean, List<Adventurer>> groupedByGold = guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .collect(Collectors.groupingBy(a -> a.getGoldEarned() < 1000));

        List<Adventurer> lowGold = groupedByGold.get(true);

        if (lowGold != null) {
            for (Adventurer adventurer : lowGold)
                adventurer.setGoldEarned((int) (adventurer.getGoldEarned() * 1.40));
        }

        return groupedByGold.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }
}
