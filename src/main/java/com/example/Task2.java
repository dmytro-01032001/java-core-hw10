package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


public class Task2 {
    static class User implements Serializable {
        private String name;
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
        private int age;
        public int getAge() {
            return age;
        }
        public void setAge(int age) {
            this.age = age;
        }
        public User(String name, int age){
            this.name = name;
            this.age = age;
        }
        public User(){}
    }
    public static void test() throws Exception {
        ArrayList<User> users = new ArrayList<User>();

        try (BufferedReader reader = new BufferedReader(new FileReader("file2.txt"))) {
            String firstLine = reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fieldValues = line.strip().split(" ");
                users.add(new User(fieldValues[0], Integer.parseInt(fieldValues[1])));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println(e.getMessage());
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(users);

        try (FileWriter writer = new FileWriter("user.json")) {
            writer.write(json);
            writer.flush();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
