package coderarmy2;

public class keywords {

//super keywords use 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EngineeringStu es1 = new EngineeringStu();
		es1.name = "Aditya";
		es1.age = 21;
		es1.rollNo = 571;
		es1.college = "EST university";

		es1.print();

	}

}

class CollegeStudent {
	String name;
	int age;
	int rollNo;

	void print() {
		System.out.println(name + "," + age + "," + rollNo);
	}
}

class EngineeringStu extends CollegeStudent {
	String college;

	void print() {
		super.print();
		System.out.println(college);
	}
}