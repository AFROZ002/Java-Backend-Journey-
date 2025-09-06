package Week_1.constructor;
//This is a default constructor example

public  class constructor1  {

//public class constructor1 {
//
//    int i;
//    String s;
//
//    public static void main(String[] args) {
//        constructor1 obj=new constructor1();
//
//        System.out.println(obj.i+" "+obj.s);
//
//    }
//}


//this below example is no argument constructor example


//public class constructor1 {
//    int i;
//    String s;
//    constructor1(){
//        i=10;
//        s="Afroz Alam";
//
//    }
//
//    public static void main(String[] args) {
//        constructor1 h1=new constructor1();
//        System.out.println(h1.i+" "+h1.s);
//    }
//}


//this below example example of without constrructor object initialization


   public  static   class student{
         String name;
         int rollno;


    }
    public static void main(String[] args) {
         student s1=new student();
         s1.name="Afroz Alam";
         s1.rollno=8;
        System.out.println(s1.name+" "+s1.rollno);

    }
}