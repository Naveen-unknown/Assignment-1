package makeone;

public class AssemblyLine extends Machine {
	    public AssemblyLine(String machineId, String name, int capacity, String status) {
	        super(machineId, name, capacity, status);
	    }

	    @Override
	    public double lineOEE() {
	        return 0.80;  
	    }
	}


