package org.example;

import java.util.ArrayList;

public class BinarySearch {
    // Binary search function that returns the location of "gold" given an ArrayList
    // If key is not present, the function returns -1
    public int binarySearch(ArrayList<Fuzzy> list){
        int low = 0;
        int high = list.size()-1;
        return binarySearch(list, low, high);
    }
    public int binarySearch(ArrayList<Fuzzy> list, int low, int high){
        if(high >= low){
            int mid = low + (high-low)/2;
            // Look for the element in the middle array
            if(list.get(mid).color.equals("gold")){
                return mid;
            }
            // Look for the element in the left subarray
            else if(list.get(mid).color.compareTo("gold") > 0){
                return binarySearch(list, low, mid-1);
            }
            // Look for the element in the right subarray
            else{
                return binarySearch(list, mid+1, high);
            }
        }
        // Return -1 if the element is not present in the array
        return -1;
    }
}
