public class Coin {
    private int denom;
    private String type;
    
    public Coin(int denom, String type) {
        this.denom = denom;
        this.type = type;
    }
    
    public int getDenom() {
        return denom;
    }
    public void setDenom(int denom) {
        this.denom = denom;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }


        Coin other = (Coin) obj;
        boolean sameType = type != null && other.type != null && type.equalsIgnoreCase(other.type);
        boolean sameDec = (denom / 10) == (other.denom / 10);
        return sameType && sameDec;
    }

    public String toString() {
        return denom + ", " + type;
    }
}