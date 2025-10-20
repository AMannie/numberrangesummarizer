package NumberRangeSummarizer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

public class numRange implements NumberRangeSummarizer
{
    //Collects comma seperated list and puts into a sorted list
    @Override
    public Collection<Integer> collect(String input)
    {
        if(input.trim().isEmpty() || input == null)
        {
            return Collections.emptyList();
        }

        //Receives input and changes input
        return Arrays.stream(input.split(","))
                .map(String :: trim)
                .map(Integer::parseInt)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public void appendRange(StringBuilder sb, int start, int end)
    {
        if(start == end)
        {
            sb.append(start);
        }
        else
        {
            sb.append(start).append("-").append(end);
        }
    }

    //Produces a list for the ranges
    @Override
    public String summarizeCollection(Collection<Integer> numbers)
    {
        if(numbers == null || numbers.isEmpty())
        {
            return "";
        }

        ArrayList<Integer> nums = new ArrayList<>(numbers);
        Collections.sort(nums);

        StringBuilder sb = new StringBuilder();
        int start = nums.get(0);
        int end = start;

        for(int i = 1; i < nums.size(); i++)
        {
            int cur = nums.get(i);
            //If number is in the current range
            if(cur == end +1)
            {
                end = cur;
            }

            //If not, end range
            else
            {
                appendRange(sb, start, end);
                end = cur;
                start = end;
                sb.append(", ");
            }
        }

        appendRange(sb, start, end);
        return sb.toString();
    }

}
