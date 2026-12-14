public class Main {
    public static void main(String[] args) {
        Student student = new Student("Amina", 20);
        student.setName("Amina Kamate");
        student.setAge(21);

        // This invalid value is rejected; the valid age remains unchanged.
        student.setAge(-1);

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
    }
}
