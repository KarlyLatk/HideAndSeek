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
      int testTwo = binary.binarySearch(sortedFuzzies);
      int testThree = linear.linearSearch(randomFuzzies);
      int testFour = binary.binarySearch(randomFuzzies);

      System.out.println(testOne);
      System.out.println(testTwo);
      System.out.println(testThree);
      System.out.println(testFour);

  }
}
