package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Task3 {

    public static void test() throws Exception {
        HashMap<String, Integer> map = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("words.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.strip().split(" ");
                for(String word:words){
                    int oldValue = map.getOrDefault(word, 0);
                    map.put(word,  oldValue + 1);
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        // System.out.println(map);
        String[] keys = map.keySet().toArray(new String[0]);
        Arrays.sort(keys, (k1, k2) -> map.get(k2).compareTo(map.get(k1)));
        for(String word:keys){
            System.out.println(String.format("%s %d", word, map.get(word)));
        }
    }
    
}
