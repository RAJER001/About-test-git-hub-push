package object.oriented.changkaisheng01;

public class TestStudent {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "张三";
        student.sex = "男";
        student.age = 18;
        student.height = 1.82;

        System.out.println(student.name);
        System.out.println(student.sex);
        System.out.println(student.age);
        System.out.println(student.height);
    }
    //描述一类事物的类叫做JavaBean类
    //javaBean类中封装了属性和行为
}
