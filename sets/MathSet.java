
public class MathSet
{
	private mySet one;
	private mySet two;

	public MathSet()
	{
		one = new mySet();
		two = new mySet();
	}

	public MathSet(String o, String t)
	{
		this();

		String[] x = o.split(" ");
		String[] y = t.split(" ");
		
		for (String token: x) {
			one.add(Integer.parseInt(token));
		}
		for (String token: y) {
			two.add(Integer.parseInt(token));

		}
		
	}

	public mySet union()
	{
		mySet result = new mySet();
		result.addAll(one);
		result.addAll(two);
		return result;
	}

	public mySet intersection()
	{
		mySet result = new mySet();
		result.addAll(one);
		result.retainAll(two);
		return result;
	}

	public mySet differenceAMinusB()
	{
		mySet result = new mySet();
		result.addAll(one);
		result.removeAll(two);
		return result;
	}

	public mySet differenceBMinusA()
	{
		mySet result = new mySet();
		result.addAll(two);
		result.removeAll(one);
		return result;
	}
	
	public mySet symmetricDifference()
	{		
		mySet result = differenceAMinusB();
		result.addAll(differenceBMinusA());
		return result;
	}	
	
	public String toString()
	{
		return "Set one " + one + "\n" +	"Set two " + two +  "\n";
	}
}