public class ThingCount implements Comparable
{
    private int count;
    private Object thing;

    public ThingCount()
    {
        thing = null;
        count = 0;
    }

    public ThingCount(Object thang, int cnt)
    {
        thing = thang;
        count = cnt;
    }

    public void setThing(Object obj)
    {
        thing = obj;
    }

    public void setCount(int cnt)
    {
        count = cnt;
    }

    public Object getThing()
    {
        return thing;
    }

    public int getCount()
    {
        return count;
    }

    public boolean equals(Object obj)
    {
        ThingCount other = (ThingCount)obj;
        if (thing == null && other.thing == null) return true;
        if (thing == null || other.thing == null) return false;
        return thing.equals(other.thing);
    }

    public int compareTo(Object obj)
    {
        ThingCount other = (ThingCount)obj;
        Comparable myThing = (Comparable)thing;
        return myThing.compareTo(other.thing);
    }

    public String toString()
    {
        return "" + thing + " - " + count;
    }
}
