package src.corejava;

public class Student {
    String name;
    int age;
    int mark;

    Student(String name, int age, int mark){
        this.name = name;
        this.age = age;
        this.mark = mark;
    }
     void printStudent(){
        System.out.println("Student Details "+this.name+" "+this.age+" "+this.mark);

    }

    static void main() {
        Student student = new Student("Abhi",26,60);
        student.printStudent();
    }
}
