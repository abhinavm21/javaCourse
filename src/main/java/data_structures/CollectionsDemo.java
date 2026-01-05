package data_structures;

import java.util.*;

public class CollectionsDemo {

    public static void main(String[] args) {
//        setDemo();
//        listDemo();
//        queueDemo();
        mapDemo();
    }

    public static void setDemo(){
        Set fruits = new HashSet();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("lemon");

        var i = fruits.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }

        System.out.println(fruits);

        fruits.remove("lemon");
        System.out.println("contains lemon? " + fruits.contains("lemon"));

        System.out.println("size: " + fruits.size());

        Set moreFruit = Set.of("pear","raisin","cherry");
        moreFruit.add("cranberry");// this will be error
        System.out.println(moreFruit);

    }

    public static void listDemo(){
        List<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("lemon");
        fruits.add("banana");
        fruits.add("orange");

//        for(String fruit :  fruits){
//            System.out.println(fruit);
//        }

        fruits.forEach(f-> {
            f="fruits: " +f;
            System.out.println(f);
        });
        fruits.forEach(System.out::println);

//        fruits.set(2,"grape");
//        fruits.add("lemon");
//        fruits.remove("lemon"); //removes first found
//        fruits.remove(3);
//        System.out.println("index 2: "+ fruits.get(2));
//        System.out.println("index of grape: "+ fruits.indexOf("grape"));
//        System.out.println("last index of lemon "+ fruits.lastIndexOf("lemon"));
//        System.out.println(fruits);


//        List moreFruit = List.of("cherry","plum");
    }

    public static void queueDemo(){
       Queue fruits = new LinkedList();
        fruits.add("apple");
        fruits.add("lemon");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("banana");

        var removed = fruits.remove();
        System.out.println("removed: "+ removed);

        System.out.println("head of queue:" + fruits.peek());
        System.out.println(fruits);
    }

    public static void mapDemo(){

       Map<String, Integer> fruitCalories = new HashMap<>();
       fruitCalories.put("apple",95);
       fruitCalories.put("lemon",20);
       fruitCalories.put("banana",105);
       fruitCalories.put("orange",45);
       fruitCalories.put("lemon",17);

       fruitCalories.putIfAbsent("lemon",15);

//       for(Map.Entry calorieInfo: fruitCalories.entrySet()){
//           System.out.println(calorieInfo.getKey() + " : " +calorieInfo.getValue());
//       }

        fruitCalories.forEach((k,v)-> System.out.println(k+ ": " +v));

//       Set mapEntries = fruitCalories.entrySet();
//       var i = mapEntries.iterator();
//
//       while(i.hasNext()){
//           Map.Entry entry = (Map.Entry)i.next();
//           System.out.println(entry.getKey());
//           System.out.println(entry.getValue());
//       }

//       fruitCalories.remove("lemon");
//
//        System.out.println(fruitCalories);
//
//        System.out.println("banana calories "+ fruitCalories.get("banana"));
//        System.out.println("contains orange ? " + fruitCalories.containsKey("orange"));
//
//        Map immutableFruitCalories = Map.of(
//                "apple",95,
//                "lemon",20,
//                "banana",105
//        );
//
    }
}
