package Workshop;

public class ArcheryCompetitor extends Competitor {
	private String bowType;

	public ArcheryCompetitor(int competitorID, Name name, String country, int score, String bowType) {
		super(competitorID, name, country, score);
		this.bowType = bowType;
	}

	public String getBowType() {
		return bowType;
	}

	@Override
	public double getOverallScore() {
		return getScore() * 1.05;
	}

	@Override
	public String getFullDetails() {
		return "[Archery] " + super.getFullDetails() + ", Bow Type: " + bowType;
	}
}
