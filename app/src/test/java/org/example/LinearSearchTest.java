package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LinearSearchTest {
    LinearSearch linearTest;
    ArrayList<Fuzzy> list;
    @BeforeEach
    public void setUp() {
        linearTest = new LinearSearch();
        list = new ArrayList<>(Arrays.asList(new Fuzzy("red"),new Fuzzy("yellow"),new Fuzzy("gold"),new Fuzzy("green"),new Fuzzy("blue")));
    }
    @Test
    public void testFind() {assertEquals(linearTest.linearSearch(list),2);}
}
