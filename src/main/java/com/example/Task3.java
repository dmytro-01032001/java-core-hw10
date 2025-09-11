package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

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
        List<String> keys = map.keySet()
                                .stream()
                                .sorted((k1, k2) -> map.get(k2).compareTo(map.get(k1)))
                                .toList();
        for(String word:keys){
            System.out.println(String.format("%s %d", word, map.get(word)));
        }
    }
    
}
