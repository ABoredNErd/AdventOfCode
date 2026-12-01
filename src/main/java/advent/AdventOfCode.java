package advent;

import advent.fileReader.FileReader;
import advent.year5.DayOne;

public class AdventOfCode {

    public static void main(String[] args){
        FileReader reader = new FileReader("inputFiles/year5/dayOne.txt");
            
        long startTime = System.currentTimeMillis();
        new DayOne(reader.fileContents());
        long endTime = System.currentTimeMillis();
        System.out.println("Run time in Millis: " + (endTime - startTime));
    }
}
