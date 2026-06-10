public class Number
{
	private int theValue;
	
	public Number(int value)
	{
		theValue = value;
	}

	public int getValue()
	{
		return theValue;
	}

	public boolean equals(Object obj)
	{
		Number other = (Number) obj;
		return theValue == other.theValue;
	}

	public int hashCode()
	{
		return theValue % 10;
	}

	public String toString()
	{
		return "" + theValue;
	}	
}