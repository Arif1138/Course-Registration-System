
public class Faculty {
	private int ID;
	private String name;
	private String surname;
	private String departmentName;
	private AssignInfo[] assignInfoList;
	public Faculty(int ID, String name, String surname, String departmentName) {
		
		this.ID=ID;
		this.name = name;
		this.surname = surname;
		this.departmentName = departmentName;
		this.assignInfoList=null;
	}
	
	public boolean withDrawAssignInfo(Course course) {
		int index =-1;
		for(int i = 0;i<assignInfoList.length;i++) {
			if(assignInfoList[i].equals(course)) {
				
				index=i;
				break;
				
			}
		}
		
		if(index==-1) {
			return false;
		}
		AssignInfo[] yeniListe = new AssignInfo[assignInfoList.length - 1];
		int k=0;
		for(int i=0;i<assignInfoList.length;i++) {
		if(i!=index) {
			yeniListe[k]=assignInfoList[i];
			k++;
		}
		
	}
this.assignInfoList=yeniListe;
		
		
		return true;
	}
	public void addAssignInfo(AssignInfo assignInfo) {
		if(assignInfoList==null) {
			assignInfoList = new AssignInfo[1];
			assignInfoList[0]=assignInfo;
		}else {
			AssignInfo[] tempArray = new AssignInfo[assignInfoList.length+1];
			for(int i=0;i<assignInfoList.length;i++) {
				tempArray[i]=assignInfoList[1];
			}
			tempArray[assignInfoList.length]=assignInfo;
			assignInfoList=tempArray;
			
		}
	}
    public void printCourseList() {
		for(int i=0;i<assignInfoList.length;i++) {
			System.out.println(assignInfoList[i]);
		}
    }

	public int getID() {
		return ID;
	}

	public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public AssignInfo[] getAssignInfoList() {
		return assignInfoList;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public void setAssignInfoList(AssignInfo[] assignInfoList) {
		this.assignInfoList = assignInfoList;
	}
	

}
