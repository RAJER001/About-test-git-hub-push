package object.oriented.changkaisheng03;

public class TestDog {
    //打印小狗所有的信息:小白,2岁
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.setName("小白");
        dog.setAge(2);
        System.out.println(dog.getName() + "," + dog.getAge());
        dog.eat(dog.getAge(), dog.getName());
    }
}
