package designpatterns.filter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

/**
 * JUnit tests for {@link OrCriteria} (Filter pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class OrCriteriaTest {

    /**
     * The sample persons from the lecture demo.
     * Rationale: rebuilt before every test so no test can affect another.
     */
    private List<Person> persons;

    /**
     * Creates the test class.
     */
    public OrCriteriaTest() {
    }

    /**
     * Builds the list of sample persons before each test.
     */
    @Before
    public void setUp() {
        persons = new ArrayList<Person>();
        persons.add(new Person("Robert", "Male", "Single"));
        persons.add(new Person("John", "Male", "Married"));
        persons.add(new Person("Laura", "Female", "Married"));
        persons.add(new Person("Diana", "Female", "Single"));
        persons.add(new Person("Mike", "Male", "Single"));
        persons.add(new Person("Bobby", "Male", "Single"));
    }

    /**
     * Returns the names of the given persons, in order.
     *
     * @param list the persons
     * @return their names
     */
    private List<String> getNames(List<Person> list) {
        List<String> names = new ArrayList<String>();
        for (Person person : list) {
            names.add(person.getName());
        }
        return names;
    }

    /**
     * Test of meetCriteria method, of class OrCriteria.
     * Single OR female, with no duplicates: John is neither.
     */
    @Test
    public void testMeetCriteria() {
        System.out.println("meetCriteria");
        Criteria instance = new OrCriteria(new CriteriaSingle(), new CriteriaFemale());

        List<String> expResult, result;

        // positive
        expResult = Arrays.asList("Robert", "Diana", "Mike", "Bobby", "Laura");
        result = getNames(instance.meetCriteria(persons));
        assertEquals(expResult, result);

        // negative
        assertFalse(result.contains("John"));
        assertNotEquals(getNames(persons), result);

        // the original list is not changed by filtering
        assertEquals(6, persons.size());
    }
}
