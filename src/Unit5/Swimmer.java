package Unit5;

public class Swimmer implements Comparable<Swimmer> {

	int height, weight, age;

	public Swimmer() {
		height = 0;
		weight = 0;
		age = 0;
	}

	public Swimmer(int ht, int wt, int age) {
		height = ht;
		weight = wt;
		this.age = age;
	}

	public void setWeight(int wt) {
		weight = wt;
	}

	public void setHeight(int ht) {
		height = ht;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Object clone() {
		return new Swimmer(height, weight, age);
	}

	public int getWeight() {
		return weight;
	}

	public int getHeight() {
		return height;
	}

	public int getAge() {
		return age;
	}

	public boolean equals(Swimmer o) {
		if (this.age == o.age && this.height == o.height && this.weight == o.weight) {
			return true;
		}
		return false;
	}

	public int compareTo(Swimmer rhs) {
		if (height != rhs.height) return height - rhs.height;
		if (weight != rhs.weight) return weight - rhs.weight;
		return age - rhs.age;
	}

	public String toString() {
		return height + " " + weight + " " + age;
	}
}
