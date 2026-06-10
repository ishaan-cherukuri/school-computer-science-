
import java.util.HashSet;

public class TeamSet {
	private HashSet<Wrestler> wrestSet;

	public TeamSet()
	{
		wrestSet = new HashSet<Wrestler>();
	}
	public void addWrestler(Wrestler w)
	{
		wrestSet.add(w);
	}
	public void removeWrestler(Wrestler w)
	{
		wrestSet.remove(w);
	}
	public double avgWeight()
	{
		double total = 0;
		for (Wrestler w : wrestSet)
			total += w.getWeight();
		return total / wrestSet.size();
	}
	public TeamSet lightweight()
	{
		TeamSet result = new TeamSet();
		for (Wrestler w : wrestSet)
			if (w.getWeight() < 120)
				result.addWrestler(w);
		return result;
	}
	public HashSet<Wrestler> getWrestSet()
	{
		return wrestSet;
	}
	public String toString()
	{
		return wrestSet.toString();
	}
}