package Workshop;

public class AdvancedCompetitor extends AnupCompetitor {
	public AdvancedCompetitor(int id, Name name, String country, int score) {
		super(id, name, "Advanced", country, score);
	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore() * 1.2;
	}

	// Child-specific method for Q11
	public void extraTraining() {
		System.out.println(getName().getFullName() + " is attending advanced extra training!");
	}
}
