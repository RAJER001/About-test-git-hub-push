package object.oriented.changkaisheng03;

public class Dog {
    /*
    小狗有属性:姓名、年龄。

    行为:吃骨头

    实现以下需求

    要求1:小狗的年龄:0~15岁

    要求2:打印小狗所有的信息:小白,2岁

    要求3:调用吃骨头的方法打印效果:2岁的小白,正在吃骨头
    */
    private String name;
    private int  age;

    //name对应的get/set方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //age对应的get/set方法
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age >= 0 && age <= 15) {
            this.age = age;
        }
    }

    //吃骨头的方法
    public void eat(int  age, String name) {
        System.out.println(age + "岁的" + name + "正在吃骨头");
    }

    //总结
    //一个private属性,对应一个get/set方法, 也就是get函数调用获取属性值,set函数调用设置属性值
    //另一个类访问私有属性,必须通过get/set方法,set方法在合理的情况下,可以修改属性值, get方法可以获取属性值
}
