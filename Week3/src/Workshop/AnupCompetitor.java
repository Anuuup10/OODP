package Workshop;

public class AnupCompetitor {
	private final int competitorID;
	private Name name;
	private String level;
	private String country;
	private int score;

	public AnupCompetitor(int competitorID, Name name, String level, String country, int score) {
		if (competitorID < 0) {
			System.out.println("Invalid competitorID: cannot be negative. Setting to 0.");
			this.competitorID = 0;
		} else {
			this.competitorID = competitorID;
		}
		this.name = name;
		this.level = validateLevel(level);
		this.country = country;
		this.score = validateScore(score);
	}

	// Getters
	public int getCompetitorID() {
		return competitorID;
	}

	public Name getName() {
		return name;
	}

	public String getLevel() {
		return level;
	}

	public String getCountry() {
		return country;
	}

	public int getScore() {
		return score;
	}

	// Setters
	// Note: competitorID is final (Q6), so it cannot have a setter that reassigns it:
	// public void setCompetitorID(int id) {
	//     if (id >= 0) this.competitorID = id; // Compilation error: cannot assign a value to final variable competitorID
	// }

	public void setName(Name name) {
		this.name = name;
	}

	public void setLevel(String level) {
		this.level = validateLevel(level);
	}

	private String validateLevel(String level) {
		if (level != null && (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced"))) {
			return level;
		}
		System.out.println("Invalid level! Must be Beginner, Intermediate, or Advanced. Defaulting to Beginner.");
		return "Beginner";
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public void setScore(int score) {
		this.score = validateScore(score);
	}

	private int validateScore(int score) {
		if (score >= 0 && score <= 100) {
			return score;
		}
		System.out.println("Invalid score! Must be between 0 and 100. Setting to 0.");
		return 0;
	}

	// Base method (overridden by subclasses)
	public double getOverallScore() {
		return score;
	}

	// Q5 Overloading 1: Average of integer scores
	public double getOverallScore(int s1, int s2, int s3) {
		return (s1 + s2 + s3) / 3.0;
	}

	// Q5 Overloading 2: Weighted average based on competitor level
	public double getOverallScore(int s1, int s2, int s3, boolean weighted) {
		double avg = (s1 + s2 + s3) / 3.0;
		if (!weighted) {
			return avg;
		}
		double weight = 1.0;
		if ("Beginner".equals(level)) {
			weight = 0.8;
		} else if ("Intermediate".equals(level)) {
			weight = 1.0;
		} else if ("Advanced".equals(level)) {
			weight = 1.2;
		}
		return avg * weight;
	}
}
