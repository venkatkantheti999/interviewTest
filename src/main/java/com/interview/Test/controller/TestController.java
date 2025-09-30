package com.interview.Test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class TestController {

    @GetMapping("/getHelloWorld")
    public String getMethodCall() {
        System.out.println("Hello World");
        return "Hello World";
    }

    @GetMapping("/getDistinctValues")
    public List<Integer> getDistinctValues() {

        //  List - 1,2,2,3,4,5,5,6,6

        //Map sort by value
        //Karthik, 5
        //Phani, 2
        //Sudheer, 6

        List<Integer> intergerList = Arrays.asList(1, 2, 2, 3, 4, 5, 5, 6, 6);
        System.out.println("Input: " + intergerList);

        List<Integer> withoutDuplicates = intergerList.stream().distinct().toList();

        System.out.println("Result: " + withoutDuplicates);
        return withoutDuplicates;
    }

    @GetMapping("/countOfInt")
    public Map<Integer, Long> groupingValuesInList() {
        //List - 1, 2, 2, 3, null, 4, 5, 5, 2, 6, 6, 2, null
        //Remove nulls and print frequency elements which is how many times it is repeating the same number
        //Ex: 5 is repeated 2 times
        List<Integer> integerList = Arrays.asList(1,2,2,3,null,4,5,5,2,6,6,2,null);

        Map<Integer, Long> frequency = integerList.stream()
                .filter(i-> !(i ==null))
                .collect(Collectors.groupingBy(n->n,Collectors.counting()));

        System.out.println(frequency);
        return frequency;
    }

    @GetMapping("/sortedValues")
    public List<Map.Entry<String,Integer>> mapWithSortedValues() {
        Map<String,Integer> mappedValues = new HashMap<>();
        mappedValues.put("Venkat",10);
        mappedValues.put("Karthik",5);
        mappedValues.put("Phani",2);
        mappedValues.put("Sudheer",6);

        System.out.println("Input map: "+mappedValues);

        return  mappedValues.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .toList();
                //.forEach(entry-> System.out.println(entry.getKey()+" = "+entry.getValue()));
    }

}
