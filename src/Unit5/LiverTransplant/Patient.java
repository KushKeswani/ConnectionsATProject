package Unit5.LiverTransplant;


public class Patient {

	private String name;
	private int age;                        // age in years
	private int distanceFromDonorHospital;  // in miles
	private int timeOnList;                 // days on waitlist

	public Patient(String name, int age, int distanceFromDonorHospital, int timeOnList) {
		this.name = name;
		this.age = age;
		this.distanceFromDonorHospital = distanceFromDonorHospital;
		this.timeOnList = timeOnList;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public int getDistanceFromDonorHospital() {
		return distanceFromDonorHospital;
	}

	public int getTimeOnList() {
		return timeOnList;
	}


	public boolean hasHigherPriorityThan(Patient other) {
		if (this.age != other.age) {
			return this.age < other.age;  
		}
		if (this.distanceFromDonorHospital != other.distanceFromDonorHospital) {
			return this.distanceFromDonorHospital < other.distanceFromDonorHospital;  
		}
		return this.timeOnList > other.timeOnList;  
	}

	@Override
	public String toString() {
		return name + " [age=" + age + ", dist=" + distanceFromDonorHospital + " mi, wait=" + timeOnList + " days]";
	}
}
