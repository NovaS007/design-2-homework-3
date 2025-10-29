package party;

import adventurerattributes.*;
import java.util.List;

/**
 * Represents an adventurer with the attributes: name, age, role, gold earned, and list of skills.
 */
public class Adventurer {
    private String name;
    private int age;
    private Roles role;
    private double goldEarned;
    List<Skills> skills;

    /**
     * Constructs an Adventurer with the specified attributes.
     *
     * @param name       The name of the adventurer.
     * @param age        The age of the adventurer.
     * @param role       The role of the adventurer.
     * @param goldEarned The amount of gold earned by the adventurer.
     * @param skills     The list of skills possessed by the adventurer.
     */
    public Adventurer(String name, int age, Roles role, double goldEarned, List<Skills> skills) {
        this.name = name;
        this.age = age;
        this.role = role;
        this.goldEarned = goldEarned;
        this.skills = skills;
    }

    // Getters and Setters
    /**
     * Gets the name of the adventurer.
     *
     * @return The name of the adventurer.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the adventurer if the provided name is not empty.
     *
     * @param name The new name for the adventurer.
     */
    public void setName(String name) {
        if (!name.isEmpty())
            this.name = name;
    }

    /**
     * Gets the age of the adventurer.
     *
     * @return The age of the adventurer.
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the age of the adventurer if the provided age is non-negative.
     *
     * @param age The new age for the adventurer.
     */
    public void setAge(int age) {
        if (age >= 0)
            this.age = age;
    }

    /**
     * Gets the role of the adventurer.
     *
     * @return The role of the adventurer.
     */
    public Roles getRole() {
        return role;
    }

    /**
     * Sets the role of the adventurer.
     *
     * @param role The new role for the adventurer.
     */
    public void setRole(Roles role) {
        this.role = role;
    }

    /**
     * Gets the amount of gold earned by the adventurer.
     *
     * @return The amount of gold earned by the adventurer.
     */
    public double getGoldEarned() {
        return goldEarned;
    }

    /**
     * Sets the amount of gold earned by the adventurer.
     *
     * @param goldEarned The new amount of gold earned by the adventurer.
     */
    public void setGoldEarned(double goldEarned) {
        this.goldEarned = goldEarned;
    }

    /**
     * Gets the list of all skills possessed by the adventurer.
     *
     * @return The list of all skills possessed by the adventurer.
     */
    public List<Skills> getAllSkills() {
        return skills;
    }

    /**
     * Checks if the adventurer possesses a specific skill.
     *
     * @param desiredSkill The skill to check for.
     * @return true if the adventurer possesses the skill, false otherwise.
     */
    public boolean getASkill(Skills desiredSkill) {
        return this.skills.contains(desiredSkill);
    }

    /**
     * Sets the list of skills possessed by the adventurer.
     *
     * @param skills The new list of skills for the adventurer.
     */
    public void setSkills(List<Skills> skills) {
        this.skills = skills;
    }

    /**
     * Returns a string representation of the adventurer.
     *
     * @return A string representation of the adventurer.
     */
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