package designpatterns.filter;

import java.util.ArrayList;
import java.util.List;

/**
 * Criteria that keeps only female persons.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class CriteriaFemale implements Criteria {

    /**
     * Returns the female persons from the given list (case-insensitive match).
     *
     * @param persons the persons to filter
     * @return a new list with only the persons whose gender is "Female"
     */
    @Override
    public List<Person> meetCriteria(List<Person> persons) {
        List<Person> femalePersons = new ArrayList<Person>();
        for (Person person : persons) {
            if (person.getGender().equalsIgnoreCase("FEMALE")) {
                femalePersons.add(person);
            }
        }
        return femalePersons;
    }
}
