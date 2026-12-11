public class EmployeeExample {
    static class Employee {
        protected int salary = 8_000_000;
    }

    static class Lecturer extends Employee {
        protected int benefits = 5_000_000;
    }

    public static void main(String[] args) {
        Lecturer lecturer = new Lecturer();
        System.out.println("Lecturer in UEU");
        System.out.println("Salary  : " + lecturer.salary);
        System.out.println("Benefit : " + lecturer.benefits);
    }
}
