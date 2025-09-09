package makeone;
import java.util.List;

public class ProductionSchedule {
	    public void planWO(WorkOrder wo) {
	        wo.setState("Planned");
	    }

	    public void startWO(WorkOrder wo) {
	        wo.startWO();
	    }

	    public void pauseWO(WorkOrder wo) {
	        wo.setState("Paused");
	    }

	    public void completeWO(WorkOrder wo) {
	        wo.setState("Completed");
	    }

	    public void computeKPIs(List<Machine> machines) {
	        for (Machine m : machines) {
	            System.out.println("OEE for " + m.name + ": " + m.lineOEE());
	        }
	    }
	}


