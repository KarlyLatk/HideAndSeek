package org.example;

import java.util.ArrayList;

public class LinearSearch {
    // Linear search function that returns the location of "gold" given an ArrayList
    // Goes through the entire ArrayList and checks each element one-by-one.
    public int linearSearch(ArrayList<Fuzzy> list) {
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).color.equals("gold")){
                return i;
            }
        }
        return -1;
    }
}
