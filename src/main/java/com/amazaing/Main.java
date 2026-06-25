package com.amazaing;

import com.amazaing.annotations.Author;
import com.amazaing.annotations.MyClass;
import com.amazaing.annotations.TaskInfo;
import com.amazaing.annotations.Version;

public class Main {
    static void main() {

//        ANOTACIONES

        Author author = MyClass.class.getAnnotation(Author.class);
        System.out.println(author);
        System.out.println(author.name());

        TaskInfo taskInfo = MyClass.class.getAnnotation(TaskInfo.class);
        System.out.println(taskInfo);
        System.out.println(taskInfo.priority());
    }

    @Author(name = "Adrián")
    public static void myMethod() {};

    @Version("1.0")
    public static void myMethod2() {};
}
