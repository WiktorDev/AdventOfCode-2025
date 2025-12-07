package pl.ycode.aoc.days;

import pl.ycode.aoc.utils.FileUtils;
import java.util.List;

public class Day1 implements AocDay {
    @Override
    public void run() {
        int dial = 50;
        int zeroNumbers = 0;

        int zeroCountPart2 = 0;

        List<String> items = FileUtils.readLines("day1.txt");
        for (String item : items) {
            char direction = item.charAt(0);
            int number = Integer.parseInt(item.substring(1));


            for (int i = 1; i <= number; i++) {
                if (direction == 'L') {
                    dial = (dial - 1 + 100) % 100; // ruch w lewo
                } else {
                    dial = (dial + 1) % 100;       // ruch w prawo
                }

                if (dial == 0) {
                    zeroCountPart2++; // każde wskazanie 0 w trakcie rotacji
                }
            }

            if (dial == 0) zeroNumbers++;
        }

        System.out.println("Part 1: " + zeroNumbers);
        System.out.println("Part 2: " + zeroCountPart2);
    }
}
