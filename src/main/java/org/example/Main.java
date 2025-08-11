package org.example;

public class Main {
    public static void main(String[] args) {
        StudentDaoImpl dao = new StudentDaoImpl();

        Student s = new Student();
        s.setFirstName("Ivan");
        s.setLastName("Ivanov");
        s.setEmail("ivan@example.com");

        dao.save(s);
        System.out.println("Saved student: " + s);
    }
}
