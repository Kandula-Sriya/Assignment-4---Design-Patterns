package designpatterns.filter;

import java.util.List;

/**
 * A filtering rule in the <b>Filter</b> (Criteria) pattern (structural).
 * <p>
 * Each implementation keeps only the persons that satisfy one condition.
 * Criteria can be combined with {@link AndCriteria} and {@link OrCriteria}.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public interface Criteria {

    /**
     * Filters a list of persons.
     *
     * @param persons the persons to filter (not modified)
     * @return a new list containing only the persons that meet this criteria
     */
    List<Person> meetCriteria(List<Person> persons);
}
