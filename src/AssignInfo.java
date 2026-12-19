
public class AssignInfo {
	private String assignResult;
	private String assignMessage;
	private Course course;
	public String getAssignResult() {
		return assignResult;
	}
	public String getAssignMessage() {
		return assignMessage;
	}
	public Course getCourse() {
		return course;
	}
	public void setAssignResult(String assignResult) {
		this.assignResult = assignResult;
	}
	public void setAssignMessage(String assignMessage) {
		this.assignMessage = assignMessage;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	@Override
    public String toString() {
        
        String courseName = (course != null) ? course.getName() : "Unknown Course";
        return courseName + " - " + assignResult + " (" + assignMessage + ")";
    }

}
