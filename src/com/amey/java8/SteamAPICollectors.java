package com.amey.java8;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SteamAPICollectors {

    static void main() {
        List<Integer> list = Arrays.asList(1,12,2,11,3,4,5,6,11,7,8,9,10);
        List<String> stringList = Arrays.asList("one", "two", "three", "four", "five", "six");

        Stream<Integer> myStream = list.stream(); //can not use myStream again - IllegalStateException: stream has already been operated upon or closed

        List<Integer> list1 = list.stream().toList();
        System.out.println("To List = " + list1);

        Set<Integer> list2 = list.stream().collect(Collectors.toSet());
        System.out.println("To Set = " + list2);

        List<Integer> list3 = list.stream().sorted().collect(Collectors.toList());
        System.out.println("Sorted List = " + list3);

        Map<Integer, Integer> m =  list.stream().sorted().collect(Collectors.toMap(e->e, s->s, (existingValue, newValue) -> existingValue));
        System.out.println("To Map = " + m);

        TreeSet<Integer> treeSet = list.stream().collect(Collectors.toCollection(TreeSet::new));
        System.out.println("To treeSet = " + treeSet);

        Long count = list.stream().collect(Collectors.counting());
        System.out.println("count = " + count);

        //Joining
        String joinString = stringList.stream().collect(Collectors.joining());
        System.out.println("\njoining = " + joinString);

        String joinStringDelimiter = stringList.stream().collect(Collectors.joining("-"));
        System.out.println("joining with Delimiter = " + joinStringDelimiter);

        //Partitioning
        Map<Boolean, List<String>> partitioningByMap = stringList.stream().collect(Collectors.partitioningBy(s -> s.length() > 3));
        System.out.println("\npartitioningByCharLength = " + partitioningByMap);

        Map<Boolean, Long> partitioningByMapCount = stringList.stream().collect(Collectors.partitioningBy(s -> s.length() > 3, Collectors.counting()));
        System.out.println("partitioningByMapCount = " + partitioningByMapCount);

        //--Grouping
        Map<Integer, List<String>> groupingByMap = stringList.stream().collect(Collectors.groupingBy(s -> s.length()));
        System.out.println("\ngroupingByMap = " + groupingByMap);

        Map<Integer, String> groupingByMapDownStreamOperation = stringList.stream().collect(Collectors.groupingBy(s -> s.length(), Collectors.joining("-")));
        System.out.println("groupingByMapDownStreamOperation = " + groupingByMapDownStreamOperation);

        Map<Integer, List<String>> groupingByMapDownStreamMappingOperation = stringList.stream().collect(Collectors.groupingBy(s -> s.length(),
                Collectors.mapping(e -> e.toUpperCase(), Collectors.toList())));
        System.out.println("groupingByMapDownStreamMappingOperation = " + groupingByMapDownStreamMappingOperation);

        //--Aggregate function
        Optional<Integer> min = list.stream().collect(Collectors.minBy((a, b) -> a.compareTo(b)));
        System.out.println("\nmin = " + min.get());

        Optional<Integer> max = list.stream().collect(Collectors.maxBy(Comparator.comparing(e->e)));
        System.out.println("max = " + max.get());

        Integer sum = list.stream().collect(Collectors.summingInt(e -> e));
        System.out.println("sum = " + sum);

        Double avg = list.stream().collect(Collectors.averagingInt(e -> e));
        System.out.println("avg = " + avg);

        //--summarizingInt
        IntSummaryStatistics summery = list.stream().collect(Collectors.summarizingInt(e -> e));
        System.out.println("\nMin by IntSummaryStatistics = " + summery.getMin());
        System.out.println("Max by IntSummaryStatistics = " + summery.getMax());
        System.out.println("Sum by IntSummaryStatistics = " + summery.getSum());
        System.out.println("Average by IntSummaryStatistics = " + summery.getAverage());
        System.out.println("Count by IntSummaryStatistics = " + summery.getCount());
    }
}
