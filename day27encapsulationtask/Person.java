package day27encapsulationtask;

public class Person {
	
	private String name;
	private int age;
	private String country;
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
    public void setCounrty(String country) {
			this.country=country;
	}
    public String getCountry() {
			return country;
	
    }
	public static void main(String[] args) {
		
		Person p=new Person();
		p.setName("PRITI");
		p.setAge(23);
		p.setCounrty("INDIA");
		
		System.out.println("Name="+(p.getName()));
		System.out.println("Age="+(p.getAge()));
		System.out.println("Country="+(p.getCountry()));
		
	
		
	}

}
