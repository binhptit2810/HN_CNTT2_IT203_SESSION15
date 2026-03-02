import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Bai05 {
    static class Patient {
        private String id;
        private String name;

        public Patient(String id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "ID: " + id + " | Ten: " + name;
        }
    }
    static class TreatmentStep {
        private String description;
        private String time;

        public TreatmentStep(String description, String time) {
            this.description = description;
            this.time = time;
        }

        @Override
        public String toString() {
            return description + " - Thoi gian: " + time;
        }
    }
    static class EmergencyCase {

        private Patient patient;
        private Stack<TreatmentStep> steps = new Stack<>();

        public EmergencyCase(Patient patient) {
            this.patient = patient;
        }

        public void addStep(TreatmentStep step) {
            steps.push(step);
            System.out.println("Them buoc: " + step);
        }

        public TreatmentStep undoStep() {
            if (steps.isEmpty()) {
                System.out.println("Khong co buoc nao de Undo!");
                return null;
            }
            TreatmentStep removed = steps.pop();
            System.out.println("Da Undo buoc: " + removed);
            return removed;
        }

        public void displaySteps() {
            if (steps.isEmpty()) {
                System.out.println("Chua co buoc xu ly nao.");
                return;
            }

            System.out.println("Cac buoc xu ly (tu dau den hien tai)");
            for (TreatmentStep step : steps) {
                System.out.println(step);
            }
        }

        public Patient getPatient() {
            return patient;
        }
    }
    static class EmergencyCaseQueue {

        private Queue<EmergencyCase> cases = new LinkedList<>();

        public void addCase(EmergencyCase c) {
            cases.offer(c);
            System.out.println("Da tiep nhan: " + c.getPatient());
        }

        public EmergencyCase getNextCase() {
            if (cases.isEmpty()) {
                System.out.println("Khong con benh nhan nao!");
                return null;
            }
            EmergencyCase c = cases.poll();
            System.out.println("Dang xu ly benh nhan: " + c.getPatient());
            return c;
        }
    }
    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        // Them benh nhan vao Queue
        EmergencyCase case1 = new EmergencyCase(new Patient("BN01", "Nguyen Van A"));
        EmergencyCase case2 = new EmergencyCase(new Patient("BN02", "Tran Thi B"));

        queue.addCase(case1);
        queue.addCase(case2);

        System.out.println("\n--- Bat dau xu ly ---\n");

        // Xu ly benh nhan dau tien
        EmergencyCase current = queue.getNextCase();

        if (current != null) {

            current.addStep(new TreatmentStep("Tiep nhan", "20:00"));
            current.addStep(new TreatmentStep("Chan doan", "20:05"));
            current.addStep(new TreatmentStep("Tiem thuoc", "20:10"));

            System.out.println();
            current.displaySteps();

            System.out.println("\nPhat hien sai sot -> Undo buoc gan nhat\n");
            current.undoStep();

            System.out.println();
            current.displaySteps();
        }

        System.out.println("\n Chuyen sang benh nhan tiep theo \n");

        EmergencyCase next = queue.getNextCase();

        if (next != null) {
            next.addStep(new TreatmentStep("Tiep nhan", "20:20"));
            next.displaySteps();
        }
    }
}