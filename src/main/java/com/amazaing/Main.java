package com.amazaing;

import com.amazaing.enums.Category;
import com.amazaing.enums.User;

public class Main {
    static void main() {
        User user = new User("Adrián");
        System.out.println(user);

        Category category = Category.GOLD;
        System.out.println("Category: " + category + " Points: " + category.POINTS);
    }
}
