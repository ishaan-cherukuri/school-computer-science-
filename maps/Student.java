public class Student implements Comparable<Student> {
    private final String firstName;
    private final String lastName;
    private final int id;

    public Student(String firstName, String lastName, int id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getId() {
        return id;
    }

    @Override
    public int compareTo(Student other) {
        int cmp = this.lastName.compareTo(other.lastName);
        if (cmp != 0) return cmp;
        cmp = this.firstName.compareTo(other.firstName);
        if (cmp != 0) return cmp;
        return Integer.compare(this.id, other.id);
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return this.id == other.id
                && this.firstName.equals(other.firstName)
                && this.lastName.equals(other.lastName);
    }

    public int hashCode() {
        int result = firstName.hashCode();
        result = 31 * result + lastName.hashCode();
        result = 31 * result + id;
        return result;
    }

    public String toString() {
        return firstName + " " + lastName + " (ID: " + id + ")";
    }
}
