package object.oriented.changkaisheng05;

import object.oriented.changkaisheng04.Student;

public class TestStaticKey {
     /*
        学生有如下属性:姓名,年龄,老师

        一个班级中,所有学生都是共享同一个老师

        第一名学生:小诗诗,19岁

        第二名学生:小丹丹,20岁

        最初都是小雯老师上课,有一天小丹丹申请换老师,换成了阿玮老师

        利用static模拟上述效果
        */
     public static void main(String[] args) {
          //创建第一个学生对象
          //两个人共同的任课老师
          staticKey.teacherName = "小雯老师";

          //第一个对象
          staticKey student1 = new staticKey("小诗诗",19);
          System.out.println("第一名学生: " + student1.name + " " + student1.age);
          //任课老师
          System.out.println("老师: " + staticKey.teacherName);

          //第二个对象
          staticKey student2 = new staticKey("小丹丹",20);
          System.out.println("第二名学生: " + student2.name + " " + student2.age);
          //任课老师
          System.out.println("老师: " + staticKey.teacherName);

          //换老师
          staticKey.teacherName = "阿玮老师";
          System.out.println("两个人的共同老师换成了: " + staticKey.teacherName);
     }
}
