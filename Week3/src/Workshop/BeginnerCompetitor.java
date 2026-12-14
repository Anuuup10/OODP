package Workshop;

public class BeginnerCompetitor extends AnupCompetitor {
	public BeginnerCompetitor(int id, Name name, String country, int score) {
		super(id, name, "Beginner", country, score);
	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore() * 0.8;
	}
}
