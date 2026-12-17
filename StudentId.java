public class StudentId {

    String name;
    int id;

    StudentId(String n, int i) {
        name = n;
        id = i;

    }

    public static void main(String[] args) {
        StudentId s = new StudentId("Aklima", 267909);

        System.out.println("Name: " + s.name);
        System.out.println("ID: " + s.id);
    }
}
