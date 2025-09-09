package makeone;

public class Operator {
	    private String operatorId,name,grade,shift;
	    private String[] skills;
 
	    public Operator(String operatorId, String name, String grade, String[] skills, String shift) {
	        this.operatorId = operatorId;
	        this.name = name;
	        this.grade = grade;
	        this.skills = skills;
	        this.shift = shift;
	    }

	    public String getName() { 
	    	return name;
	    }
	}


