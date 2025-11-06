package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Program {

    public static void main(String[] args) {

        List<Person> pirates = new ArrayList<>();

        pirates.add(new Person("Monkey D.", "Luffy", 19));
        pirates.add(new Person("Roronoa", "Zoro", 21));
        pirates.add(new Person("Nami", "", 20));
        pirates.add(new Person("Usopp", "", 19));
        pirates.add(new Person("Vinsmoke", "Sanji", 21));
        pirates.add(new Person("Tony Tony", "Chopper", 17));
        pirates.add(new Person("Nico", "Robin", 30));
        pirates.add(new Person("Franky", "", 36));
        pirates.add(new Person("Brook", "", 90));
        pirates.add(new Person("Jinbe", "", 46));

        //look for the name zoro
        //create a stream and filter function
        System.out.println("=========== Looking for Zoro ===========");
        List<Person> lookForZoro = pirates.stream()
                .filter(Person -> Person.getLastName().equalsIgnoreCase("zoro"))
                .toList();
        lookForZoro.forEach(person -> System.out.println(person.getLastName()));

        //create stream function
        //calculate the average age of all people in the original list
        System.out.println("=========== Average Age ===========");
        int sumOfAges = pirates.stream()
                .map(Person::getAge)
                .reduce(0, Integer::sum);//this was originally: 0,(sum, age) -> sum + age
                                                    //reduce function: 0 -> (0,1) 0 + 1 = 1 etc..
        //find the the total number of elements in the list
        int listSize = pirates.size();
        int avgAge = sumOfAges/listSize;
        System.out.printf("%d\n", avgAge);

        //display the age of the oldest person
        System.out.println("=========== Oldest Person ===========");
        int oldest = pirates.stream()
                .map(Person::getAge)
                .reduce(0,(older, age) -> (older < age) ? age:older);//TERNARY OPERATOR STRUCTURE: condition ? valueIfTrue : valueIfFalse
                //if the AGE is greater than the current older value, update the max. Otherwise, keep the current OLDER.
        System.out.printf("%d\n", oldest);

        //display the age of the youngest person
        System.out.println("=========== Youngest Person ===========");
        int youngestAge = pirates.stream()
                .map(Person::getAge)
                .reduce(oldest, (Math :: min ));//simpler way to find the min, can also be used to find the max
        System.out.println(youngestAge);
    }
}
