package advent.year5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/**
 * DayOne
 */
public class DayOne {

    public DayOne(List<String> data){
        Map<String, Long> count = new HashMap<>();
        for (String line : data) {
            if(count.containsKey(line)){
                Long c = count.get(line);
                c += 1;
                count.put(line, c);
            } else {
                count.put(line, 1L);
            }
        }
        ArrayList<Long> values = new ArrayList<>(count.values());
        Collections.sort(values, Collections.reverseOrder());

        Long result = 0l;
        List<Integer> added =  new ArrayList<>();
        for(int x = 0; x < 3; x++) {
            int ount = 0;
            for (Entry<String,Long> eSet : count.entrySet()) {
                if(eSet.getValue() == values.get(x) && !added.contains(ount)){
                    added.add(ount);
                    Long value = Long.valueOf(eSet.getKey());
                    if(result == 0l){
                        result = value;
                    } else {
                        result *= value;
                    }
                }
                ount ++;
            }
        }
        System.out.println(result);
    }
}
