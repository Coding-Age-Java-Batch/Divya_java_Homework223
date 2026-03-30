package ArrayList;
//Question 7: Search Element in ArrayList
//Problem: Check if a specific element exists in ArrayList.
//Requirements:
//● Use contains() method
//● Return true/false or index
//Test Scenario:
//List: [10, 20, 30], Search: 20 → Output: Found at index 1

import java.util.ArrayList;

class Search {

 public static void main(String[] args) {
  ArrayList<Integer> s = new ArrayList<>();
  int target=20;

  s.add(10);
  s.add(20);
  s.add(30);

  if(s.contains(50)){
   System.out.println("elements found:");
  }
  else{
   System.out.println("element not found");
  }

  }

 }
