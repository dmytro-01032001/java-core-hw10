package com.example;

import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Task1 {
    public static void test() throws Exception {
        // System.out.println("Working Directory = " + System.getProperty("user.dir"));
        // System.out.println("Put the file in this directory ^^^^^" );

        String regex1 = "(\\(\\d{3}\\) \\d{3}-\\d{4})";
        String regex2 = "(\\d{3}-\\d{3}-\\d{4})";
        Pattern pattern1 = Pattern.compile(regex1);
        Pattern pattern2 = Pattern.compile(regex2);

        try (BufferedReader reader = new BufferedReader(new FileReader("file1.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher1 = pattern1.matcher(line);
                Matcher matcher2 = pattern2.matcher(line);
                if (matcher1.find() || matcher2.find()) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
