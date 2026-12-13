
class Student extends Person {

    Student(int personId, String name) {
        super(personId, name);
    }

    @Override
    void displayRole() {
        System.out.println("Role: Library Student");
        System.out.println("Student ID: " + getPersonId());
        System.out.println("Student Name: " + getName());
    }
}
