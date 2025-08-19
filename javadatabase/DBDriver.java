package javadatabase;

public class DBDriver {
	
	public static void main(String[] args) {
		StudentDB  sdb1= new StudentDB("Root", "Root");
		
		 sdb1.login("Root", "Root");
		 sdb1.addStudent("Tirth", 21, 4, "BE", 'M', "B-", 95, 9);
		 sdb1.addStudent("Pranav", 20, 3, "BCS", 'M', "AB-", 85, 2);
		 sdb1.addStudent("Shivaraj", 21, 4, "BTech", 'M', "O+", 87, 12);
		 sdb1.addStudent("Ashish", 22, 4, "BE", 'M', "B-", 65, 19);
		 sdb1.addStudent("Sonali", 19, 1, "BCA", 'F', "B-", 67, 1);
		 sdb1.addStudent("Samadhan", 20, 2, "BCom", 'M', "B+", 78, 49);
		 sdb1.addStudent("Rutuja", 21, 4, "BE", 'F', "AB+", 45, 9);
		 sdb1.addStudent("Megha", 20, 2, "BE", 'F', "b-", 97, 4);

		 
		 
		 sdb1.printDB();
		 sdb1.sortbyRoll();
		 sdb1.printDB();
		 sdb1.sortbyName();
		 sdb1.printDB();
		 sdb1.removeStudent("Tirth");
		 sdb1.printDB();
		 sdb1.serchByName("sonal");
		 sdb1.removebyRoll(12);
		 sdb1.printDB();
		 sdb1.sortByMarks();
		 sdb1.printDB();
		 
		 
	}

}
