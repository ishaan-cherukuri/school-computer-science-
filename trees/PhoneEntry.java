public class PhoneEntry implements Comparable<PhoneEntry> {
    private String name;
    private String number;

    public PhoneEntry(String name, String number) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    public int compareTo(PhoneEntry other) {
        return this.name.compareTo(other.name);
    }

    public String toString() {
        return name + " " + number;
    }
}
