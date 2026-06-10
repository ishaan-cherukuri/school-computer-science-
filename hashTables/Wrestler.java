
public class Wrestler
{
	private String name;
	private int weight;

	public Wrestler( String theName, int theWeight)
	{
		name= theName;
		weight=theWeight;
	}
	public int getWeight()
	{
		return weight;
	}
	public String getName()
	{
		return name;
	}
	public void setWeight(int theWeight)
	{
		weight = theWeight;
	}
	public boolean equals(Object obj)
	{
		if (!(obj instanceof Wrestler)) return false;
		Wrestler other = (Wrestler) obj;
		return name.equals(other.name) && weight == other.weight;
	}
	public int hashCode()
	{
		return name.hashCode() + weight;
	}
	public String toString()
	{
		return "[" + name + ", " + weight + "]";
	}
}