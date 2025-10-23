package party;

import adventurerattributes.Roles;
import adventurerattributes.Skills;

import java.util.List;

public class Adventurer {
    private String name;
    private int age;
    private Roles role;
    private double goldEarned;
    List<Skills> skills;

    public Adventurer(String name, int age, Roles role, double goldEarned, List<Skills>skills) {
        this.name = name;
        this.age = age;
        this.role = role;
        this.goldEarned = goldEarned;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Roles getRole() {
        return role;
    }

    public double getGoldEarned() {
        return goldEarned;
    }

    public List<Skills> getSkills() {
        return skills;
    }

    public boolean hasSkill(Skills desiredSkill){
        return this.skills.contains(desiredSkill);
    }

    @Override
    public String toString() {
        return "Adventurer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", role=" + role +
                ", goldEarned=" + goldEarned +
                ", skills=" + skills +
                '}';
    }
}
