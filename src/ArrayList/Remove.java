package ArrayList;
// Question 6: Basic ArrayList Operations
//Perform basic operations on ArrayList.
//Requirements:
//● Create ArrayList
//● Add elements
//● Remove and update elements
//Test Scenario:
//Add: "Java", "Python", "C++" → Remove "Python", Update "C++" to "Go"

import java.util.ArrayList;

class Remove {
    public static void main(String[] args) {
        ArrayList<String> sc = new ArrayList<>();
        sc.add("java");
        sc.add("python");
        sc.add("c++");

        sc.remove(1);
        sc.set(1,"go");

        System.out.println(sc);

    }
}
