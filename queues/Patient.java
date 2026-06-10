
public class Patient {
	private String name;
	private int meldScore;          // Medical urgency (0-40, higher is more urgent)
	private int daysWaiting;        // Time on waiting list
	private int bloodTypeMatch;     // Compatibility score (0-100, higher is better)

	public Patient() {
		name = "";
		meldScore = 0;
		daysWaiting = 0;
		bloodTypeMatch = 0;
	}
	
	public Patient(String name, int meldScore, int daysWaiting, int bloodTypeMatch) {
		this.name = name;
		this.meldScore = meldScore;
		this.daysWaiting = daysWaiting;
		this.bloodTypeMatch = bloodTypeMatch;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public int getMeldScore() {
		return meldScore;
	}
	
	public void setMeldScore(int meldScore) {
		this.meldScore = meldScore;
	}
	
	public int getDaysWaiting() {
		return daysWaiting;
	}
	
	public void setDaysWaiting(int daysWaiting) {
		this.daysWaiting = daysWaiting;
	}
	
	public int getBloodTypeMatch() {
		return bloodTypeMatch;
	}
	
	public void setBloodTypeMatch(int bloodTypeMatch) {
		this.bloodTypeMatch = bloodTypeMatch;
	}
	

	public double getCompositeScore() {
		double meldComponent = (meldScore / 40.0) * 0.40;          
		double waitingComponent = (Math.min(daysWaiting, 365) / 365.0) * 0.35; 
		double bloodComponent = (bloodTypeMatch / 100.0) * 0.25;  
		return meldComponent + waitingComponent + bloodComponent;
	}

	public String toString() {
		return String.format("%s (MELD: %d, Waiting: %d days, Blood Match: %d%%, Score: %.3f)",
			name, meldScore, daysWaiting, bloodTypeMatch, getCompositeScore());
	}

	
}