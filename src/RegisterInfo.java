
public class RegisterInfo {
	private Course course;
	private String result;
	private int registerID;
	private String registerMessage;
	public Course getCourse() {
		return course;
	}
	public String getResult() {
		return result;
	}
	public int getRegisterID() {
		return registerID;
	}
	public String getRegisterMessage() {
		return registerMessage;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public void setRegisterID(int registerID) {
		this.registerID = registerID;
	}
	public void setRegisterMessage(String registerMessage) {
		this.registerMessage = registerMessage;
	}
	@Override
    public String toString() {
       
        String courseName = (course != null) ? course.getName() : "Unknown Course";
        return courseName + " - " + result + " (" + registerMessage + ")";
    }
	

}
