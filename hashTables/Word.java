public class Word
{
	private String theValue;
	
	public Word(String value)
	{
		theValue = value;
	}

	public String getValue()
	{
		return theValue;
	}

	public boolean equals(Object obj)
	{
		Word other = (Word) obj;
		return theValue.equals(other.theValue);
	}

	public int hashCode()
	{
		int hash = 0;
		String lower = theValue.toLowerCase();
		for (int i = 0; i < lower.length(); i++)
		{
			char c = lower.charAt(i);
			if (c >= 'a' && c <= 'z')
				hash = hash * 31 + (c - 'a' + 1);
		}
		return Math.abs(hash);
	}

	public String toString()
	{
		return theValue;
	}
}