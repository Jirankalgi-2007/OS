
class Student{

	int rollNo,age;
	String name;
	double percentage;
	String grade;
	boolean status;

	public void setValue(int rollNo, String name, double percentage,int age,String grade,boolean status)
	{
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
		this.percentage = percentage;
		this.grade = grade;
		this.status = status;
	}

	public void display(){
		System.out.println("Roll No. : "+rollNo+"\nName : "+name+"\nAge : "+age+"\nPercentage : "+percentage+"\nGrade : "+grade);
		if(status){
			System.out.println("Stutus : Not defaulter");
		}
		else{
			System.out.println("Stutus : defaulter");
		}
	}
	public static void main(String args[])
	{
		Student s1 = new Student();
		s1.setValue(33,"Rahul",91,20,"A",true);
		s1.display();
		Integer marks[] = {90,80,80,50,80};
		int Total = 0;

		for(Integer i : marks){
			Total +=i;
			System.out.println(i);
		}
		int avg = Total/5;
		System.out.println("Total Marks : "+Total+" \nAverage Marks : "+avg);
		
	}
}