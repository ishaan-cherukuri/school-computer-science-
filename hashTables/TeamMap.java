import java.util.HashMap;
import java.util.Set;

public class TeamMap {

	private HashMap<Integer, TeamSet> wrestMap;

	public TeamMap()
	{
		wrestMap = new HashMap<Integer, TeamSet>();
	}
	private int getGroup(int weight)
	{
		return (weight - 100) / 10;
	}
	public void addWrestler(Wrestler w)
	{
		int group = getGroup(w.getWeight());
		if (!wrestMap.containsKey(group))
			wrestMap.put(group, new TeamSet());
		wrestMap.get(group).addWrestler(w);
	}
	public int getWeightGroup(Wrestler w)
	{
		for (Integer key : wrestMap.keySet())
			if (wrestMap.get(key).getWrestSet().contains(w))
				return key;
		return -1;
	}
	public void changeWeightGroup(Wrestler w, int newGroup)
	{
		if (newGroup < getGroup(w.getWeight()))
			return;
		int currentGroup = getWeightGroup(w);
		if (currentGroup != -1)
			wrestMap.get(currentGroup).removeWrestler(w);
		if (!wrestMap.containsKey(newGroup))
			wrestMap.put(newGroup, new TeamSet());
		wrestMap.get(newGroup).addWrestler(w);
	}
	public void changeWeight(Wrestler w, int newWeight)
	{
		int currentGroup = getWeightGroup(w);
		if (currentGroup != -1)
			wrestMap.get(currentGroup).removeWrestler(w);
		w.setWeight(newWeight);
		int newGroup = getGroup(newWeight);
		if (!wrestMap.containsKey(newGroup))
			wrestMap.put(newGroup, new TeamSet());
		wrestMap.get(newGroup).addWrestler(w);
	}
	public String toString()
	{
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i <= 9; i++)
			if (wrestMap.containsKey(i) && wrestMap.get(i).getWrestSet().size() > 0)
				sb.append("Weight Group ").append(i).append(": ").append(wrestMap.get(i)).append("\n");
		return sb.toString();
	}
}