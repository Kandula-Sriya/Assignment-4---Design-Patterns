package designpatterns.filter;

import java.util.List;

/**
 * Combines two criteria with a logical OR: a person must meet at least one.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class OrCriteria implements Criteria {

    /**
     * First criteria. Rationale: stored so the OR can be evaluated later.
     */
    private final Criteria criteria;

    /**
     * Second criteria; its matches are added to the first one's (no duplicates).
     */
    private final Criteria otherCriteria;

    /**
     * Creates an OR combination of two criteria.
     *
     * @param criteria      the first criteria
     * @param otherCriteria the second criteria
     */
    public OrCriteria(Criteria criteria, Criteria otherCriteria) {
        this.criteria = criteria;
        this.otherCriteria = otherCriteria;
    }

    /**
     * Keeps the persons that meet either criteria, without duplicates.
     *
     * @param persons the persons to filter
     * @return the persons that satisfy the first or the second criteria
     */
    @Override
    public List<Person> meetCriteria(List<Person> persons) {
        List<Person> firstCriteriaItems = criteria.meetCriteria(persons);
        List<Person> otherCriteriaItems = otherCriteria.meetCriteria(persons);

        for (Person person : otherCriteriaItems) {
            if (!firstCriteriaItems.contains(person)) {
                firstCriteriaItems.add(person);
            }
        }
        return firstCriteriaItems;
    }
}
