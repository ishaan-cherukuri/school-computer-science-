public class Monster {
    private int ht;
    private int wt;
    private int age;

    public Monster(int ht, int wt, int age) {
        this.ht = ht;
        this.wt = wt;
        this.age = age;
    }

    public int getHt()  { return ht; }
    public int getWt()  { return wt; }
    public int getAge() { return age; }

    public int compareTo(Monster other) {
        if (this.ht != other.ht) return this.ht - other.ht;
        if (this.wt != other.wt) return this.wt - other.wt;
        return this.age - other.age;
    }

    public String toString() {
        return ht + " " + wt + " " + age;
    }
}
