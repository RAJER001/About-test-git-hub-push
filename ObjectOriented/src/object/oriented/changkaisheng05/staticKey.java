package object.oriented.changkaisheng05;

public class staticKey {
    //关于static关键字

    /*
    1.static关键字修饰成员变量:叫做静态成员变量, 被该类所有对象所共享
    方式一:类名调用
    方式二:对象名调用

    2.static关键字修饰成员方法:叫做静态成员方法, 被该类所有对象所共享

    */

    /*
        学生有如下属性:姓名,年龄,老师

        一个班级中,所有学生都是共享同一个老师

        第一名学生:小诗诗,19岁

        第二名学生:小丹丹,20岁

        最初都是小雯老师上课,有一天小丹丹申请换老师,换成了阿玮老师

        利用static模拟上述效果
        */

    String name;
    int age;

    //构造方法
    public staticKey(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public staticKey() {
    }

    //teacherName被所有对象所共享
    //静态变量
    static String teacherName;
}
