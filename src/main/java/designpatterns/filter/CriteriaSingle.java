package designpatterns.filter;

import java.util.ArrayList;
import java.util.List;

/**
 * Criteria that keeps only single persons.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class CriteriaSingle implements Criteria {

    /**
     * Returns the single persons from the given list (case-insensitive match).
     *
     * @param persons the persons to filter
     * @return a new list with only the persons whose maritalstatus is "Single"
     */
    @Override
    public List<Person> meetCriteria(List<Person> persons) {
        List<Person> singlePersons = new ArrayList<Person>();
        for (Person person : persons) {
            if (person.getMaritalStatus().equalsIgnoreCase("SINGLE")) {
                singlePersons.add(person);
            }
        }
        return singlePersons;
    }
}
