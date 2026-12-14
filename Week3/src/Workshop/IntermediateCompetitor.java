package Workshop;

public class IntermediateCompetitor extends AnupCompetitor {
	public IntermediateCompetitor(int id, Name name, String country, int score) {
		super(id, name, "Intermediate", country, score);
	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore() * 1.0;
	}
}
