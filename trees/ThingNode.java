public class ThingNode
{
    ThingCount value;
    ThingNode left;
    ThingNode right;

    public ThingNode(ThingCount value)
    {
        this.value = value;
        left = null;
        right = null;
    }
}
