package demo;


import java.util.*;

public class MapExtendable {
    public static void main(String[] args) {


        String s ="vaibhav";
       s =  s.concat("vimal");

        System.out.println(s);



        List<String> firstListId = new ArrayList<>();
        firstListId.add("One");
        firstListId.add("Two");
        firstListId.add("Three");
        firstListId.add("Four");
        firstListId.add("Five");
        firstListId.add("Six");

//        System.out.println(firstListId);

        List<String> firstStudentName = new ArrayList<>();
        firstStudentName.add("Raghav");
        firstStudentName.add("Rahul");
        firstStudentName.add("Anjana");
        firstStudentName.add("Swati");
        firstStudentName.add("Rani");
        firstStudentName.add("Anshika");

//        System.out.println(firstStudentName);

        Set<List<String>> set1 = new HashSet<>();
        set1.add(firstStudentName);
//        System.out.println(set1);

        List<Set<List<String>>> firstValue = new ArrayList<>();
        firstValue.add(set1);
//        System.out.println(set1);


        List<String> secondList = new ArrayList<>();
        secondList.add("1");
        secondList.add("2");
        secondList.add("3");
        secondList.add("4");
        secondList.add("5");
        secondList.add("6");

//        System.out.println(secondList);

        List<String> fruit = new ArrayList<>();
        fruit.add("Apple");
        fruit.add("Banana");
        fruit.add("Carrot");
        fruit.add("Guava");
        fruit.add("Grapes");
        fruit.add("Kiwi");

//        System.out.println(fruit);

        Set<List<String>> set2 = new HashSet<>();
        set2.add(fruit);

        List<Set<List<String>>> secondValue = new ArrayList<>();
        secondValue.add(set2);
//        System.out.println(set2);


        List<String> thirdList = new ArrayList<>();
        thirdList.add("FirstColourName");
        thirdList.add("SecondColourName");
        thirdList.add("ThirdColourName");
        thirdList.add("FourthColourName");
        thirdList.add("FiveColourName");
        thirdList.add("SixColourName");

        List<String> colour = new ArrayList<>();
        colour.add("White");
        colour.add("Black");
        colour.add("Green");
        colour.add("Purple");
        colour.add("Yellow");
        colour.add("Silver");

        System.out.println(colour);
        Set<List<String>> set3 = new HashSet<>();
        set3.add(colour);

        List<Set<List<String>>> thirdValue = new ArrayList<>();
        thirdValue.add(set3);


        List<String> fourthList = new ArrayList<>();
        fourthList.add("");

        Map<List<String>, List<Set<List<String>>>> showInfo = new HashMap<>();
        showInfo.put(firstListId, firstValue);
        showInfo.put(secondList, secondValue);
        showInfo.put(thirdList, thirdValue);
        System.out.println(showInfo);

        for (Map.Entry<List<String>, List<Set<List<String>>>> entry : showInfo.entrySet()) {
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }

    }
}
