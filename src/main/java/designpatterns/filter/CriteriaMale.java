package designpatterns.filter;

import java.util.ArrayList;
import java.util.List;

/**
 * Criteria that keeps only male persons.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class CriteriaMale implements Criteria {

    /**
     * Returns the male persons from the given list (case-insensitive match).
     *
     * @param persons the persons to filter
     * @return a new list with only the persons whose gender is "Male"
     */
    @Override
    public List<Person> meetCriteria(List<Person> persons) {
        List<Person> malePersons = new ArrayList<Person>();
        for (Person person : persons) {
            if (person.getGender().equalsIgnoreCase("MALE")) {
                malePersons.add(person);
            }
        }
        return malePersons;
    }
}
