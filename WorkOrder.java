package makeone;

public class WorkOrder {
	    private String wId, productName,dueDate,state;

	    public WorkOrder(String wId, String productName,String dueDate, String state) {
	        this.wId = wId;
	        this.productName = productName;
	        this.dueDate = dueDate;
	        this.state = state;
	    }
 
	    public String getWId() { 
	    	return wId;
	    }
	    public void setState(String state) { 
	    	this.state = state;
	    }

	    public void startWO() {
	        this.state = "Started";
	    }

	    public void updateProgress(String newState) {
	        this.state = newState;
	    }

	    public void computeWO() {
	        System.out.println("Computing WO for: " + productName);
	    }

	    public void computeWO(String metric) {
	        System.out.println("Computing WO with metric: " + metric);
	    }
	}


