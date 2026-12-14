package Workshop;

public class Competitor {
	private int competitorID;
	private Name name;
	private String country;
	private int score;

	public Competitor(int competitorID, Name name, String country, int score) {
		this.competitorID = competitorID;
		this.name = name;
		this.country = country;
		this.score = score;
	}

	public int getCompetitorID() {
		return competitorID;
	}

	public Name getName() {
		return name;
	}

	public String getCountry() {
		return country;
	}

	public int getScore() {
		return score;
	}

	public double getOverallScore() {
		return score;
	}

	public String getFullDetails() {
		return "Competitor ID: " + competitorID
				+ ", Name: " + name.getFullName()
				+ ", Country: " + country
				+ ", Score: " + score
				+ ", Overall Score: " + getOverallScore();
	}
}
