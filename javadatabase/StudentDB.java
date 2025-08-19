package javadatabase;

public class StudentDB {
	private String uname;
	private String pass;

	private Student[] db = new Student[10];
	private boolean checkLogin;

	private int size; // For the array size in which records are available

	public StudentDB() {

	}

	public StudentDB(String uname, String pass) {
		this.uname = uname;
		this.pass = pass;
		System.out.println("DB created SuccessFully");
	}
	// --------------------Login Feature--------------------------

	public boolean login(String uname, String pass) {
		if (uname == this.uname && pass == this.pass) {
			checkLogin = true;
			System.out.println("Login SuccessFul");
			return true;

		}
		System.out.println("invalid Credntial");
		return false;
	}

//--------------------------Add Student or Insert Feature----------------------------
	public boolean addStudent(String name, int age, int year, String degree, char gender, String bloodgrp, int marks,
			int roll) {
		if (checkLogin) {
			if (size < db.length * 0.7) {
				db[size] = new Student(name, age, year, degree, gender, bloodgrp, marks, roll);
				size++;
//				System.out.println(name+" Student added");
				return true;
			} else {
				Student temp[] = new Student[db.length * 2];
				for (int i = 0; i < size; i++) {
					temp[i] = db[i];

				}
				db = temp;
				db[size] = new Student(name, age, year, degree, gender, bloodgrp, marks, roll);
				size++;
//				System.out.println(name + " Student Added ");
				return true;

			}

		}
		System.out.println("Plese login");
		return false;
	}

	// -------------------------Print Feature-----------------------------
	public void printDB() {
		if (checkLogin) {
			for (int i = 0; i < size; i++) {
				System.out.println(db[i]);
			}

		} else {
			System.out.println("Please Login");
		}
	}

	// -----------------------Sort by RollNo feature------------------

	public void sortbyRoll() {
		if (checkLogin) {
			for (int i = 0; i < size - 1; i++) {
				for (int j = 0; j < size - 1 - i; j++) {
					if (db[j].roll > db[j + 1].roll) {
						Student temp = db[j];
						db[j] = db[j + 1];
						db[j + 1] = temp;
					}
				}

			}
		} else {
			System.out.println("Please Login");
		}
		System.out.println("-----------DB Sorted By RollNo-------------");

	}
	// --------------------------------Sort by
	// name feature----------------------------------------

	public void sortbyName() {
		if (checkLogin) {
			for (int i = 0; i < size - 1; i++) {
				for (int j = 0; j < size - 1 - i; j++) {
					if (db[j].name.compareTo(db[j + 1].name) > 0) {
						Student temp = db[j];
						db[j] = db[j + 1];
						db[j + 1] = temp;

					}
				}
			}
		}
		System.out.println("-----------DB Sorted By Name-------------");
	}

	// ---------------------------Sort by Marks 
	// feature-----------------------------
	public void sortByMarks() {
    	if(checkLogin) {
    		for(int i = 0 ;i<size-1;i++) {
    			for(int j = 0; j<size-1-i;j++) {
    				if(db[j].marks > db[j+1].marks) {
    					Student temp = db[j];
    					db[j]= db[j+1];
    					db[j+1] = temp;
    					
    				}
    			}
    		}
    	}
    	System.out.println("-----------DB Sorted By Marks-------------");
    }

	// -----------------------------------Remove Student by name
	// feature-------------------------------------
	public boolean removeStudent(String name) {
		if (checkLogin) {
			int i;
			for (i = 0; i < size; i++) {
				if (db[i].name.equals(name)) {
					break;

				}
			}
			if (i < size) {
				Student temp[] = new Student[db.length - 1];

				for (int j = 0; j < size; j++) {
					if (j < i) {
						temp[j] = db[j];

					} else if (j > i) {
						temp[j - 1] = db[j];
					}
				}
				size--;
				db = temp;
				System.out.println(name + " Student removed from DB ");
				return true;

			} else {
				System.out.println("Student not found");
				return false;

			}

		}

		System.out.println("please Login");
		return false;

	}

	// -----------------------------Search element
	// feature---------------------------------------

	public boolean serchByName(String name) {
		if (checkLogin) {
			for (int i = 0; i < size; i++) {
				if (db[i].name.equalsIgnoreCase(name)) {
					System.out.println(name + " Student is found ");
					return true;

				}

			}
			System.out.println("Student not found");
			return false;
		}
		System.out.println("Please Login");
		return false;
	}

	// --------------------------------Remove by roll number
	// feature-------------------------
	public boolean removebyRoll(int roll) {
		if (checkLogin) {
			int i;
			for (i = 0; i < size; i++) {
				if (db[i].roll == roll) {
					break;
				}
			}
			if (i < size) {
				Student temp[] = new Student[db.length - 1];
				for (int j = 0; j < size; j++) {
					if (j < i) {
						temp[j] = db[j];

					} else if (j > i) {
						temp[j - 1] = db[j];
					}
				}
				size--;
				db = temp;
				System.out.println("Roll no " + roll + " removed Sussesfully");
				return true;

			} else {
				System.out.println("Roll no not found");
				return false;
			}
		}

		System.out.println("Please login");
		return false;

	}
}
