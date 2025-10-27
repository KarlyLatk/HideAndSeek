package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BinarySearchTest {
    BinarySearch binaryTest;
    ArrayList<Fuzzy> list;
    @BeforeEach
    public void setUp() {
        binaryTest = new BinarySearch();
        list = new ArrayList<>(Arrays.asList(new Fuzzy("red"),new Fuzzy("yellow"),new Fuzzy("gold"),new Fuzzy("green"),new Fuzzy("blue")));
    }
    @Test
    public void testFind() {assertEquals(binaryTest.binarySearch(list),2);}
}
