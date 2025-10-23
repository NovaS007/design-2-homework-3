package party;

import adventurerattributes.Roles;
import adventurerattributes.Skills;

import java.util.List;

public class Adventurer {
    private String name;
    private int age;
    private Roles role;
    private int goldEarned;
    List<Skills> skills;

    public Adventurer(String name, int age, Roles role, int goldEarned, List<Skills> skills) {
        this.name = name;
        this.age = age;
        this.role = role;
        this.goldEarned = goldEarned;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!name.isEmpty())
            this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0)
            this.age = age;
    }

    public Roles getRole() {
        return role;
    }

    public void setRole(Roles role) {
        this.role = role;
    }

    public double getGoldEarned() {
        return goldEarned;
    }

    public void setGoldEarned(int goldEarned) {
        this.goldEarned = goldEarned;
    }

    public List<Skills> getAllSkills() {
        return skills;
    }

    public boolean getASkill(Skills desiredSkill) {
        return this.skills.contains(desiredSkill);
    }

    public void setSkills(List<Skills> skills) {
        this.skills = skills;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("This is the adventurer ").append(name).append(".\n")
                .append("They are ").append(age).append(" years old.\n")
                .append("Their role is a ").append(role).append(".\n")
                .append("They have ").append(goldEarned).append("g.\n")
                .append("They have the following skills:\n");

        for (Skills skill : skills) {
            sb.append("- ").append(skill).append("\n");
        }

        return sb.toString();
    }
}

