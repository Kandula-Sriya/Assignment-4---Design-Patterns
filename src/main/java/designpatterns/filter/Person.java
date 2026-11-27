package designpatterns.filter;

/**
 * A person: the object that criteria are applied to in the <b>Filter</b>
 * (Criteria) pattern example.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Person {

    /**
     * The person's name. Rationale: identifies the person in filter results.
     */
    private final String name;

    /**
     * The person's gender ("Male" or "Female").
     * Rationale: used by {@link CriteriaMale} and {@link CriteriaFemale}.
     */
    private final String gender;

    /**
     * The person's marital status ("Single" or "Married").
     * Rationale: used by {@link CriteriaSingle}.
     */
    private final String maritalStatus;

    /**
     * Creates a person.
     *
     * @param name          the person's name
     * @param gender        the person's gender, e.g. "Male" or "Female"
     * @param maritalStatus the person's marital status, e.g. "Single" or "Married"
     */
    public Person(String name, String gender, String maritalStatus) {
        this.name = name;
        this.gender = gender;
        this.maritalStatus = maritalStatus;
    }

    /**
     * Returns the person's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the person's gender.
     *
     * @return the gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * Returns the person's marital status.
     *
     * @return the marital status
     */
    public String getMaritalStatus() {
        return maritalStatus;
    }

    /**
     * Returns the person in the format printed by the demo.
     *
     * @return a readable description of this person
     */
    @Override
    public String toString() {
        return "Person : [ Name : " + name + ", Gender : " + gender
                + ", Marital Status : " + maritalStatus + " ]";
    }
}
