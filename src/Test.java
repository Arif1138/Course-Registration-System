
public class Test {
	public static void main (String[] args) {
		Student ayse = new Student("Ayse","Caliskan","Computer Engineering",150180001,4);
		Student mehmet = new Student("Mehmet","Yilmaz","Computer Engineering",150180088,3);
		Student ali = new Student("Ali","Ozdemir","English",450181112,1);
		Student elif = new Student("Elif","Ozturk","English",450181145,2);
		
		Faculty sanem = new Faculty(111,"Sanem","Arslan Yilmaz","Computer Engineering");
		Faculty fatma = new Faculty(222,"Fatma","Corut Ergin","Computer Engineering");
		
		Course cse1141 = new Course("Computer Engineering","CSE1141",15,1,10,9);
		Course eng4000 = new Course("English","ENG4000",12,2,1,0);
		
		RegisterInfo reg1 = cse1141.registerCourse(ayse);
		System.out.println("Test -> Course : "+reg1.getCourse().getName()+"\tResult : "+reg1.getResult()+"\tMessage : "+reg1.getRegisterMessage());
		 reg1 = cse1141.registerCourse(mehmet);
		System.out.println("Test -> Course : "+reg1.getCourse().getName()+"\tResult : "+reg1.getResult()+"\tMessage : "+reg1.getRegisterMessage());
		 reg1 = eng4000.registerCourse(ali);
		System.out.println("Test -> Course : "+reg1.getCourse().getName()+"\tResult : "+reg1.getResult()+"\tMessage : "+reg1.getRegisterMessage());
		 reg1 = eng4000.registerCourse(ayse);
		System.out.println("Test -> Course : "+reg1.getCourse().getName()+"\tResult : "+reg1.getResult()+"\tMessage : "+reg1.getRegisterMessage());
		reg1 = eng4000.registerCourse(elif);
		System.out.println("Test -> Course : "+reg1.getCourse().getName()+"\tResult : "+reg1.getResult()+"\tMessage : "+reg1.getRegisterMessage());
		
		System.out.println("-------------------------------------------------------------------------------------------------");
		
		ayse.printCourseList();
		mehmet.printCourseList();
		ali.printCourseList();
		elif.printCourseList();
		
		cse1141.registerReplacementList();
		
		AssignInfo ass1 = cse1141.assignInstructor(sanem, false);
		System.out.println("Test -> Course : "+ass1.getCourse().getName()+"\tResult : "+ass1.getAssignResult()+"\tMessage : "+ass1.getAssignMessage());
		System.out.println();
		
		ass1 = cse1141.assignInstructor(fatma, true);
		System.out.println("Test -> Course : "+ass1.getCourse().getName()+"\tResult : "+ass1.getAssignResult()+"\tMessage : "+ass1.getAssignMessage());
		
		sanem.printCourseList();
		fatma.printCourseList();
		
		cse1141.registerReplacementList();
		
		mehmet.printCourseList();
		cse1141.printStudentList();
	}

}
