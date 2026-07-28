package my.edu.utar;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class SimpleClassTestV3 {

    SimpleClass sc = new SimpleClass(5, 3);

    @Before
    public void setup() {
        sc.initializeArray();
    }

    @Test
    public void testGetSumNumbers() {
        int result = sc.getSumNumbers();
        assertEquals(25, result);
    }

    @Test
    public void testFindLargestNumber() {
        int result = sc.findLargestNumber();
        assertEquals(7, result);
    }

    @Test
    public void testFindSmallestNumber() {
        int result = sc.findSmallestNumber();
        assertEquals(3, result);
    }
}