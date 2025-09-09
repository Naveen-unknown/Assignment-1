package makeone;

public class Machine {
	    protected String machineId,name,status;
		protected WorkOrder assignedWO;
	    protected int capacity;

	    public Machine(String machineId, String name, int capacity, String status) {
	        this.machineId = machineId;
	        this.name = name;
	        this.capacity = capacity;
	        this.status = status;
	    }

	    public void assignMachine(WorkOrder wo) {
	        this.assignedWO = wo;
	        this.status = "Assigned";
	    }

	    public double lineOEE() {
	        return 0.85;  
	    }
	}


