package ae.aoc2024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static ae.util.FileUtil.lines;

public class Day5 implements Day {

    public static void main(String[] args) throws IOException {
        Day5 day = new Day5();
        List<String> lines = lines("day5.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        Apa apa = Apa.parse(lines);
        return "" + apa.updates.stream()
                .filter(u -> u.rulesMatch(apa.orderingRules))
                .mapToLong(Update::middleValue)
                .sum();
    }

    @Override
    public String part2(final List<String> lines) {
        Apa apa = Apa.parse(lines);
        return "" + apa.updates.stream()
                .filter(u -> !u.rulesMatch(apa.orderingRules))
                .map(u -> u.orderAccordingToRules(apa.orderingRules))
                .mapToLong(Update::middleValue)
                .sum();
    }

    private static class Apa {
        final List<OrderingRule> orderingRules;
        final List<Update> updates;

        public static Apa parse(List<String> lines) {
            final List<OrderingRule> orderingRules = new ArrayList<>();
            final List<Update> updates = new ArrayList<>();
            boolean o = true;
            for (String line : lines) {
                if (line.isBlank()) {
                    o = false;
                } else if (o) {
                    orderingRules.add(OrderingRule.parse(line));
                } else {
                    updates.add(Update.parse(line));
                }
            }
            return new Apa(orderingRules, updates);
        }

        private Apa(List<OrderingRule> orderingRules, List<Update> updates) {
            this.orderingRules = orderingRules;
            this.updates = updates;
        }
    }

    private static class OrderingRule {
        private final long first;
        private final long second;

        public static OrderingRule parse(String line) {
            String[] splitted = line.split("\\|");
            return new OrderingRule(Long.parseLong(splitted[0].trim()), Long.parseLong(splitted[1].trim()));
        }

        private OrderingRule(long first, long second) {
            this.first = first;
            this.second = second;
        }
    }

    private static class Update {
        private final List<Long> pageNumbers;
        private final Map<Long, Integer> pageNumberToIndexMap = new HashMap<>();

        public static Update parse(String line) {
            String[] splitted = line.split(",");
            return new Update(Stream.of(splitted).map(s -> Long.parseLong(s.trim())).toList());
        }

        private Update(List<Long> pageNumbers) {
            this.pageNumbers = pageNumbers;
            for (int i=0; i< pageNumbers.size(); ++i) {
                pageNumberToIndexMap.put(pageNumbers.get(i), i);
            }
        }

        public boolean rulesMatch(final List<OrderingRule> orderingRules) {
            for (OrderingRule rule : orderingRules) {
                if (!ruleMatch(rule)) {
                    return false;
                }
            }
            return true;
        }

        private boolean ruleMatch(final OrderingRule rule) {
            int firstIndex = pageNumberToIndexMap.getOrDefault(rule.first, -1);
            int secondIndex = pageNumberToIndexMap.getOrDefault(rule.second, -1);
            if (firstIndex >= 0 && secondIndex >= 0) {
                return firstIndex < secondIndex;
            } else {
                return true;
            }
        }


        public Update orderAccordingToRules(final List<OrderingRule> orderingRules) {
            final List<Long> pageNumbersCopy = new ArrayList<>(this.pageNumbers);
            pageNumbersCopy.sort(new OrderingComparator(orderingRules));
            return new Update(pageNumbersCopy);
        }


        public long middleValue() {
            return pageNumbers.get(pageNumbers.size() / 2);
        }
    }

    private static final class OrderingComparator implements Comparator<Long> {
        final List<OrderingRule> orderingRules;
        public OrderingComparator(final List<OrderingRule> orderingRules) {
            this.orderingRules = orderingRules;
        }

        @Override
        public int compare(final Long o1, final Long o2) {
            for (OrderingRule rule : orderingRules) {
                if (o1 == rule.first && o2 == rule.second) {
                    return 1;
                } else if (o2 == rule.first && o1 == rule.second) {
                    return -1;
                }
            }
            return 0;
        }
    }
}
