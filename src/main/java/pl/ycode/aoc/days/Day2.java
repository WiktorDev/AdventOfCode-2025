package pl.ycode.aoc.days;

import pl.ycode.aoc.utils.FileUtils;

public class Day2 implements AocDay {

    @Override
    public void run() {
        String input = FileUtils.readLine("day2.txt");
        String[] ranges = input.split(",");

        long sumPart1 = 0;
        long sumPart2 = 0;

        for (String range : ranges) {
            String[] parts = range.split("-");
            long start = Long.parseLong(parts[0]);
            long end = Long.parseLong(parts[1]);

            for (long id = start; id <= end; id++) {
                if (isRepeatedSequenceExactTwo(id)) sumPart1 += id;
                if (isRepeatedSequenceAtLeastTwo(id)) sumPart2 += id;
            }
        }

        System.out.println("Part 1: " + sumPart1);
        System.out.println("Part 2: " + sumPart2);
    }

    private static boolean isRepeatedSequenceExactTwo(long number) {
        String str = Long.toString(number);
        int len = str.length();
        if (len % 2 != 0) return false;
        String firstHalf = str.substring(0, len / 2);
        String secondHalf = str.substring(len / 2);
        return firstHalf.equals(secondHalf);
    }

    private static boolean isRepeatedSequenceAtLeastTwo(long number) {
        String str = Long.toString(number);
        int len = str.length();

        for (int seqLen = 1; seqLen <= len / 2; seqLen++) {
            if (len % seqLen != 0) continue;

            String seq = str.substring(0, seqLen);
            StringBuilder repeated = new StringBuilder();
            int repeats = len / seqLen;
            repeated.append(seq.repeat(repeats));
            if (repeated.toString().equals(str) && repeats >= 2) return true;
        }
        return false;
    }
}
