package makeone;
import java.util.*;

	public class MfgAppMain {
	    public static void main(String[] args) {
	        WorkOrder wo1 = new WorkOrder("WO001", "GearBox", "2025-09-10", "New");
	        Machine m1 = new CNC("M001", "CNC Alpha", 100, "Idle");
	        Operator op1 = new Operator("P136", "Naveen", "A", new String[]{"Welding", "Drilling"}, "Day");

	        m1.assignMachine(wo1);

	        ProductionSchedule ps = new ProductionSchedule();
	        ps.planWO(wo1);
	        ps.startWO(wo1);
	        ps.completeWO(wo1);

	        List<Machine> machineList = new ArrayList<>();
	        machineList.add(m1);
	        machineList.add(new AssemblyLine("M002", "Assembly Beta", 200, "Idle"));

	        ps.computeKPIs(machineList);
	    }
	}


