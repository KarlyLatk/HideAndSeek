package org.example;

import java.util.ArrayList;

public class LinearSearch {
    public int linearSearch(ArrayList<Fuzzy> list) {
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).color.equals("gold")){
                return i;
            }
        }
        return -1;
    }
}
