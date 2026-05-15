package object.oriented.changkaisheng04;

import java.util.Set;

public class Student {
    /*  定义一个Javabean类描述学生:

        属性:姓名 年龄

        行为:学习,吃饭,睡觉
    */

    private String name;

//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getName() {
//        return name;
//    }

    private int age;

//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public int getAge() {
//        return age;
//    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    //构造方法
//    public  Student(){}
//
//    public Student(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }


    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    //行为控制
    public void study() {
        System.out.println("学习");
    }

    public void eat() {
        System.out.println("吃饭");
    }

    public void sleep() {
        System.out.println("睡觉");
    }
}
