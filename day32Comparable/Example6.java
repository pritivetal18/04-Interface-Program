package day32Comparable;

public class Example6 implements Comparable<Example6>{
	
	public String name;
	public String state;
	public int population;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getPopulation() {
		return population;
	}
	public void setPopulation(int population) {
		this.population = population;
	}

  @Override
public String toString() {
	return "Example6 [name=" + name + ", state=" + state + ", population=" + population + "]";
}

	@Override
	public int compareTo(Example6 ex) {
		
		return this.population -ex.population;
	}

	
}
