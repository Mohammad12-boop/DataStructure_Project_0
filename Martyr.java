package project0;

public class Martyr implements Comparable<Martyr>{

	private String name;
	private String age;
	private String eventLocation;
	private String dateOfDeath;
	private String gender;
	
	public Martyr() {
		
		this.name="";
		this.age="";
		this.eventLocation="";
		this.dateOfDeath="";
		this.gender="";
	}
	
	public Martyr (String name, String age, String eventLocation, String dateOfDeath, String gender) {
		
		this.name=name;
		this.age=age;
		this.eventLocation=eventLocation;
		this.dateOfDeath=dateOfDeath;
		this.gender=gender;
	}
	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getEventLocation() {
		return eventLocation;
	}

	public void setEventLocation(String eventLocation) {
		this.eventLocation = eventLocation;
	}

	public String getDateOfDeath() {
		return dateOfDeath;
	}

	public void setDateOfDeath(String dateOfDeath) {
		this.dateOfDeath = dateOfDeath;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		
		if (gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F")) {
			
			this.gender = gender;
		}else {
			
			System.out.println("invalid gender !\n");
		}
		
	}
	
	

	@Override
	public String toString() {
		return "Martyr [name=" + name + ", age=" + age + ", eventLocation=" + eventLocation + ", dateOfDeath="
				+ dateOfDeath + ", gender=" + gender + "]";
	}

	@Override
	public int compareTo(Martyr o) {
		
		if (this.name.equalsIgnoreCase(o.name)) {
			
			return 0;
		}
		
		return 1;
	}
}
