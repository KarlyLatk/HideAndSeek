package org.example;

import java.util.ArrayList;
import java.util.LinkedList;

public class App {
  public static void main(String[] args) {
      FuzzyListGenerator generator = new FuzzyListGenerator();
      BinarySearch binary = new BinarySearch();
      LinearSearch linear = new LinearSearch();

      ArrayList<Fuzzy> sortedFuzzies = generator.sortedRainbowFuzzies();
      ArrayList<Fuzzy> randomFuzzies = generator.randomizedRainbowFuzzies();

      int testOne = linear.linearSearch(sortedFuzzies);
      System.out.println(testOne);
      int testTwo = binary.binarySearch(sortedFuzzies);
      System.out.println(testTwo);
      int testThree = linear.linearSearch(randomFuzzies);
      System.out.println(testThree);
      int testFour = binary.binarySearch(randomFuzzies);
      System.out.println(testFour);

  }
}
