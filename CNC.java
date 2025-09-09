package makeone;

public class CNC extends Machine {
	    public CNC(String machineId, String name, int capacity, String status) {
	        super(machineId, name, capacity, status);
	    }

	    @Override
	    public double lineOEE() {
	        return 0.90;  
	    }
	}

