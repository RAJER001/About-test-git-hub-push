package object.oriented.changkaisheng04;

public class TestStudent {
    public static void main(String[] args) {
        Student student = new Student("常开胜",21);

        System.out.print("姓名: " + student.getName()+" "+"年龄: "+student.getAge());
        System.out.println();

        student.study();
        student.sleep();
        student.eat();

    }
}
