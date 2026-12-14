package Workshop;

public class ShootingCompetitor extends Competitor {
	private String weaponType;

	public ShootingCompetitor(int competitorID, Name name, String country, int score, String weaponType) {
		super(competitorID, name, country, score);
		this.weaponType = weaponType;
	}

	public String getWeaponType() {
		return weaponType;
	}

	@Override
	public double getOverallScore() {
		return getScore() * 1.15;
	}

	@Override
	public String getFullDetails() {
		return "[Shooting] " + super.getFullDetails() + ", Weapon: " + weaponType;
	}
}
