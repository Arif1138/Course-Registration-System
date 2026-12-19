
public class Course {

	private String department;
	private String name;
	private int credits;
	private int prereqYear;
	private int maxEnrollment;
	private int reservedSeats;
	private Student[] studentList;
	private Student[] replacementList;
	private Faculty instructor;
	public Course(String department, String name, int credits, int prereqYear, int maxEnrollment, int reservedSeats) {
		
		this.department = department;
		this.name = name;
		this.credits = credits;
		this.prereqYear = prereqYear;
		this.maxEnrollment = maxEnrollment;
		this.reservedSeats = reservedSeats;
		this.studentList=new Student[0];
		this.replacementList=new Student[0];
	}
	
	public RegisterInfo registerCourse(Student std) {
		RegisterInfo info = new RegisterInfo();
		info.setCourse(this);
		
		if(std.getYear()<this.getPrereqYear()) {
			info.setResult("PREREQ NOT MET");
			info.setRegisterMessage("REQUEST REJECTED PREREQUISITE");
            std.addRegisterInfo(info);
            return info;
			
		}
		int currentCount = studentList.length;
		for(Student s : this.studentList) {
			if(s != null) {
				
				currentCount++;
			}
		}
		boolean addToMainList = false;
		if(currentCount<maxEnrollment) {
			if(currentCount>=maxEnrollment*0.7) {
				addToMainList=true;
			}else {
				if(std.getMajor().equals(this.department)) {
					addToMainList=true;
				}
			}
		}
		if(addToMainList) {
			if(studentList==null) {
				studentList=new Student[1];
				studentList[0]=std;
			}else {
				Student[] temp = new Student[studentList.length+1];
				for(int i=0;i<studentList.length;i++) 
					temp[i]=studentList[i];
				temp[studentList.length]=std;
				studentList=temp;
				}
			info.setResult("APPROVED");
	        info.setRegisterMessage("REQUEST APPROVED");
		}else {
			if(studentList==null) {
				studentList=new Student[1];
				studentList[0]=std;
			}else {
				Student[] temp = new Student[studentList.length+1];
				for(int i=0;i<studentList.length;i++) 
					temp[i]=studentList[i];
				temp[studentList.length]=std;
				studentList=temp;
				}
			info.setResult("WAITING");
            info.setRegisterMessage("REQUEST WAITING - REPLACEMENT LIST");
		}
		
		std.addRegisterInfo(info);
        return info;
		
	}
	
	public AssignInfo assignInstructor(Faculty instructor,boolean force) {
		AssignInfo info = new AssignInfo();
		info.setCourse(this);
		
		if(!instructor.getDepartmentName().equals(this.department)) {
			info.setAssignResult("REJECTED");
            info.setAssignMessage("DEPARTMENT MISMATCH");
            return info;
		}
		if(this.instructor!=null && !force) {
			info.setAssignResult("REJECTED");
            info.setAssignMessage("ANOTHER INSTRUCTOR HAS ALREADY ASSIGNED");
            return info;
		}
		this.instructor=instructor;
		
        info.setAssignResult("APPROVED");
        info.setAssignMessage(instructor.getName() + " " + instructor.getSurname() + " ASSIGNED");
        instructor.addAssignInfo(info);
        registerReplacementList();

        return info;
	}
	
	public void registerReplacementList() {
		if(this.instructor==null || this.replacementList==null || this.replacementList.length==0) {
			return;
		}
		
		Student[] remainigReplacement = new Student[0];
		for(int i=0;i<replacementList.length;i++) {
			Student s = replacementList[i];
			boolean moved = false;
			
			if(studentList.length<maxEnrollment && s.getMajor().equals(this.department)) {
				Student[] tempMain = new Student[studentList.length+1];
				for(int j=0;j<studentList.length;j++)
					tempMain[i]=studentList[i];
				tempMain[studentList.length]=s;
				studentList=tempMain;
				
				for(RegisterInfo rInfo : s.getRegisgterList()) {
					if(rInfo.getCourse().equals(this)) {
						rInfo.setResult("APPROVED");
                        rInfo.setRegisterMessage("REQUEST APPROVED");
					}
				}
				moved = true;
			}
			if(!moved) {
				if(remainigReplacement.length==0) {
					remainigReplacement = new Student[1];
					remainigReplacement[0]=s;
				}else {
					Student[] tempRep = new Student[remainigReplacement.length+1];
					for(int k=0;k<remainigReplacement.length;k++) 
						tempRep[k]=remainigReplacement[k];
					tempRep[remainigReplacement.length]=s;
					remainigReplacement=tempRep;
					
				}
			}
		}
		this.replacementList=remainigReplacement;
		
		remainigReplacement = new Student[0];
		
		for(int i=0;i<replacementList.length;i++) {
			Student s = replacementList[i];
			boolean moved = false;
			
			if(studentList.length<maxEnrollment) {
				Student[] tempMain= new Student[studentList.length+1];
				for(int k=0;k<studentList.length;k++) 
					tempMain[k]=studentList[k];
				tempMain[studentList.length]=s;
				studentList=tempMain;
				
				for (RegisterInfo rInfo : s.getRegisterList()) {
                    if (rInfo.getCourse().equals(this)) {
                        rInfo.setResult("APPROVED");
                        rInfo.setRegisterMessage("REQUEST APPROVED");
                    }
                }
                moved = true;
			}
			if(!moved) {
				if(remainigReplacement.length==0) {
					remainigReplacement = new Student[1];
					remainigReplacement[0] = s;
				}else {
                    Student[] tempRep = new Student[remainigReplacement.length + 1];
                    for (int k = 0; k < remainigReplacement.length; k++) tempRep[k] = remainigReplacement[k];
                    tempRep[remainigReplacement.length] = s;
                    remainigReplacement = tempRep;
                }
			}
			
		}
		this.replacementList=remainigReplacement;
		
		
	}
	
	public void printStudentList() {
		if (studentList != null) {
            for (Student s : studentList) {
                System.out.println(s.getName() + " " + s.getSurname());
            }
        }
	}

	public String getDepartment() {
		return department;
	}

	public String getName() {
		return name;
	}

	public int getCredits() {
		return credits;
	}

	public int getPrereqYear() {
		return prereqYear;
	}

	public int getMaxEnrollment() {
		return maxEnrollment;
	}

	public int getReservedSeats() {
		return reservedSeats;
	}

	public Student[] getStudentList() {
		return studentList;
	}

	public Student[] getReplacementList() {
		return replacementList;
	}

	public Faculty getInstructor() {
		return instructor;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCredits(int credits) {
		this.credits = credits;
	}

	public void setPrereqYear(int prereqYear) {
		this.prereqYear = prereqYear;
	}

	public void setMaxEnrollment(int maxEnrollment) {
		this.maxEnrollment = maxEnrollment;
	}

	public void setReservedSeats(int reservedSeats) {
		this.reservedSeats = reservedSeats;
	}

	public void setStudentList(Student[] studentList) {
		this.studentList = studentList;
	}

	public void setReplacementList(Student[] replacementList) {
		this.replacementList = replacementList;
	}

	public void setInstructor(Faculty instructor) {
		this.instructor = instructor;
	}
	
	
	
	
}
