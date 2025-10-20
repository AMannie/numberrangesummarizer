package test;

import NumberRangeSummarizer.numRange;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.assertEquals;

public class NumberRangeSummarizerTest
{
    private final numRange summarizer = new numRange();

    @Test
    public void ValidInput()
    {
        String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";
        Collection<Integer> expect = Arrays.asList(1,3,6,7,8,12,13,14,15,21,22,23,24,31);
        assertEquals(expect, summarizer.collect(input));

    }

    @Test
    public void Ranges()
    {
        Collection<Integer> input = Arrays.asList(1, 3, 6, 7, 8, 12, 13, 14, 15, 21, 22, 23, 24, 31);
        String expect = "1, 3, 6-8, 12-15, 21-24, 31";
        assertEquals(expect, summarizer.summarizeCollection(input));
    }

    @Test
    public void SingleDigits()
    {
        Collection<Integer> input = Arrays.asList(1);
        assertEquals("1", summarizer.summarizeCollection(input));

    }

    @Test
    public void DuplicateDigits()
    {
        String input = "1, 1, 2, 2, 3";
        Collection<Integer> expect = Arrays.asList(1,2,3);
        assertEquals(expect, summarizer.collect(input));
    }

    @Test
    public void ExtraSpace()
    {
        String input = "1,  2, 3";
        Collection<Integer> expect = Arrays.asList(1,2,3);
        assertEquals(expect, summarizer.collect(input));
    }

    @Test
    public void EmptyInput()
    {
        assertEquals("", summarizer.summarizeCollection(Collections.emptyList()));
    }
}
