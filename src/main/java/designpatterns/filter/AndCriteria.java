package designpatterns.filter;

import java.util.List;

/**
 * Combines two criteria with a logical AND: a person must meet both.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class AndCriteria implements Criteria {

    /**
     * First criteria to apply.
     * Rationale: stored so the AND can be evaluated whenever it is needed.
     */
    private final Criteria criteria;

    /**
     * Second criteria, applied to the results of the first.
     */
    private final Criteria otherCriteria;

    /**
     * Creates an AND combination of two criteria.
     *
     * @param criteria      the first criteria
     * @param otherCriteria the second criteria
     */
    public AndCriteria(Criteria criteria, Criteria otherCriteria) {
        this.criteria = criteria;
        this.otherCriteria = otherCriteria;
    }

    /**
     * Keeps only the persons that meet both criteria.
     *
     * @param persons the persons to filter
     * @return the persons that satisfy the first and the second criteria
     */
    @Override
    public List<Person> meetCriteria(List<Person> persons) {
        List<Person> firstCriteriaPersons = criteria.meetCriteria(persons);
        return otherCriteria.meetCriteria(firstCriteriaPersons);
    }
}
