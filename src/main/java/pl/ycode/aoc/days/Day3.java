package pl.ycode.aoc.days;

import pl.ycode.aoc.utils.FileUtils;
import java.util.List;

public class Day3 implements AocDay {
    @Override
    public void run() {
        List<String> banks = FileUtils.readLines("day3.txt");

        int part1Count = 2;
        int part2Count = 12;

        long totalPart1 = 0;
        long totalPart2 = 0;

        for (String bank : banks) {
            long max2 = this.getMaxJoltage(bank, part1Count);
            long max12 = this.getMaxJoltage(bank, part2Count);

            totalPart1 += max2;
            totalPart2 += max12;
        }

        System.out.println("Part 1: " + totalPart1);
        System.out.println("Part 2: " + totalPart2);
    }

    private long getMaxJoltage(String bank, int count) {
        StringBuilder result = new StringBuilder();
        int n = bank.length();
        int start = 0;

        for (int remaining = count; remaining > 0; remaining--) {
            int end = n - remaining;
            char maxDigit = '0';
            int maxIndex = start;

            for (int i = start; i <= end; i++) {
                if (bank.charAt(i) > maxDigit) {
                    maxDigit = bank.charAt(i);
                    maxIndex = i;
                    if (maxDigit == '9') break;
                }
            }

            result.append(maxDigit);
            start = maxIndex + 1;
        }
        return Long.parseLong(result.toString());
    }
}
