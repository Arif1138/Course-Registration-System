
public class Student {
	private String name;
	
	private String surname;
	private String major;
	private int ID;
	private int year;
	private RegisterInfo[] registerList;
	
	Student(String name,String surname, String major,int ID,int year){
		this.name=name;
		this.surname=surname;
		this.major=major;
		this.ID=ID;
		this.year=year;
		this.registerList=null;
	}
	
	public void addRegisterInfo(RegisterInfo registerInfo) {
		if(registerList==null) {
			registerList = new RegisterInfo[1];
			registerList[0]=registerInfo;
		}else {
			RegisterInfo[] tempArray = new RegisterInfo[registerList.length+1];
			for(int i=0;i<registerList.length;i++) {
				tempArray[i]=registerList[i];
			}
			tempArray[registerList.length]=registerInfo;
			this.registerList=tempArray;
			
		}
	}
	public boolean removeRegisterInfo(Course course) {
		int index =-1;
		for(int i = 0;i<registerList.length;i++) {
			if(registerList[i].equals(course)) {
				
				index=i;
				break;
				
			}
		}
		
		if(index==-1) {
			return false;
		}
		RegisterInfo[] yeniListe = new RegisterInfo[registerList.length - 1];
		int k=0;
		for(int i=0;i<registerList.length;i++) {
		if(i!=index) {
			yeniListe[k]=registerList[i];
			k++;
		}
		}
		this.registerList=yeniListe;
		
		
		return true;
		
	}
    public void printCourseList() {
    	for(int i=0;i<registerList.length;i++) {
    		System.out.println(registerList[i]);
    	}
	
    }
    public int getTotalCredit() {
    	int totalCredit=0;
    	for(int i=0;i<registerList.length;i++) {
    		totalCredit += registerList[i].getCourse().getCredits();
    	}
    	return totalCredit;
    	
    }
    public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}

	public String getMajor() {
		return major;
	}

	public int getID() {
		return ID;
	}

	public int getYear() {
		return year;
	}

	public RegisterInfo[] getRegisgterList() {
		return registerList;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public void setRegisgterList(RegisterInfo[] regisgterList) {
		this.registerList = regisgterList;
	}
	public RegisterInfo[] getRegisterList() { return registerList; }





}
