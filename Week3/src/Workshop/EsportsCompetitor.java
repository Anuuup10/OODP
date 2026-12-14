package Workshop;

public class EsportsCompetitor extends Competitor {
	private String gamePlayed;

	public EsportsCompetitor(int competitorID, Name name, String country, int score, String gamePlayed) {
		super(competitorID, name, country, score);
		this.gamePlayed = gamePlayed;
	}

	public String getGamePlayed() {
		return gamePlayed;
	}

	@Override
	public double getOverallScore() {
		return getScore() * 1.1;
	}

	@Override
	public String getFullDetails() {
		return "[Esports] " + super.getFullDetails() + ", Game: " + gamePlayed;
	}
}
