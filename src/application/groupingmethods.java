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

public class groupingmethods {
    public static List<Adventurer> filterSkill (List <Guild> guildList, Skills filteredSkill){
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .filter(a -> a.hasSkill(filteredSkill))
                .collect(Collectors.toList());
    }

    public static Map<Roles, List<Adventurer>> groupedRoles(List <Guild> guildList){
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .collect(Collectors.groupingBy(Adventurer :: getRole));
    }

    public static Optional<Adventurer> hasMostSkills(List <Guild> guildList){
        return guildList.stream()
                .flatMap(g -> g.getAdventurers().stream())
                .max(Comparator.comparingInt(a -> a.getSkills().size()));
    }
}
