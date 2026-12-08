package javastuff;

public class ArrayOfObjects {
    public static class Student {
        public String name;
        public String surname;
        //....
        public Student(String name, String surname) {
            this.name=name;
            this.surname=surname;
        }
    }
    public static void main(String[] args) {
        Student[] myClass=new Student[2];
        myClass[0] = new Student("Mark", "Veltzer");
        myClass[1] = new Student("Shay", "Sarid");
        for(int i=0;i<myClass.length; i++) {
            System.out.println("Studnet "+i+" is "+myClass[i]);
        }
    }
}
