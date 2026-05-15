package object.oriented.changkaisheng02;

public class TestTeacher {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.name = "常开胜";
        teacher.age = 21;

        //调用信息
        System.out.println(teacher.name + " " + teacher.age);

        //调用方法
        teacher.teach();
        teacher.eat();
        teacher.sleep();
    }
}
