public class Swimmer implements Comparable<Swimmer> {

	int height, weight, age;
	
	public Swimmer()
	{
        height = 0;
        weight = 0;
        age = 0;
	}
	
	public Swimmer(int height, int weight, int age)
	{
		this.height = height;
		this.weight = weight;
		this.age = age;
	}
	
	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public Object clone()
	{
		return new Swimmer(this.height, this.weight, this.age);
	}
	
	public boolean equals(Object o)
	{
		if(!(o instanceof Swimmer))
			return false;
		Swimmer s = (Swimmer) o;
		return this.height == s.height && this.weight == s.weight && this.age == s.age;
	}
    
	@Override
	public int compareTo(Swimmer o) {
		return Integer.compare(this.age, o.age);
	}
	
	public String toString()
	{
		return height + " " + weight + " " + age;
	}

}