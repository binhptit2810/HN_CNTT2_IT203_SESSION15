import java.util.PriorityQueue;
import java.util.Comparator;

public class Bai04 {
    static class EmergencyPatient {
        private String id;
        private String name;
        private int priority;
        private int arrivalOrder;

        public EmergencyPatient(String id, String name, int priority, int arrivalOrder) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.arrivalOrder = arrivalOrder;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getPriority() {
            return priority;
        }

        public int getArrivalOrder() {
            return arrivalOrder;
        }

        @Override
        public String toString() {
            String level = (priority == 1) ? "Cap cuu" : "Thong thuong";
            return "ID: " + id + " | Ten: " + name + " | Muc do: " + level;
        }
    }

    // =========================
    // Lop EmergencyQueue
    // =========================
    static class EmergencyQueue {

        private int counter = 0;

        private PriorityQueue<EmergencyPatient> queue =
                new PriorityQueue<>(new Comparator<EmergencyPatient>() {
                    @Override
                    public int compare(EmergencyPatient p1, EmergencyPatient p2) {

                        // So sanh muc do uu tien
                        if (p1.getPriority() != p2.getPriority()) {
                            return p1.getPriority() - p2.getPriority();
                        }

                        // Neu cung muc do -> FIFO
                        return p1.getArrivalOrder() - p2.getArrivalOrder();
                    }
                });

        public void addPatient(EmergencyPatient p) {
            counter++;
            EmergencyPatient newPatient =
                    new EmergencyPatient(p.getId(), p.getName(), p.getPriority(), counter);

            queue.offer(newPatient);
            System.out.println("Da them benh nhan: " + newPatient);
            displayQueue();
        }

        public EmergencyPatient callNextPatient() {
            if (queue.isEmpty()) {
                System.out.println("Khong co benh nhan nao!");
                return null;
            }

            EmergencyPatient p = queue.poll();
            System.out.println("Dang kham: " + p);
            displayQueue();
            return p;
        }

        public void displayQueue() {
            if (queue.isEmpty()) {
                System.out.println("Danh sach dang rong.");
                System.out.println("---------------------");
                return;
            }

            System.out.println("Danh sach benh nhan cho kham");
            for (EmergencyPatient p : queue) {
                System.out.println(p);
            }
            System.out.println("---------------------");
        }
    }

    public static void main(String[] args) {

        EmergencyQueue eq = new EmergencyQueue();

        eq.addPatient(new EmergencyPatient("BN01", "Nguyen Van A", 2, 0));
        eq.addPatient(new EmergencyPatient("BN02", "Tran Thi B", 1, 0));
        eq.addPatient(new EmergencyPatient("BN03", "Le Van C", 2, 0));
        eq.addPatient(new EmergencyPatient("BN04", "Pham Thi D", 1, 0));

        System.out.println("\n Bat dau goi kham \n");

        eq.callNextPatient();
        eq.callNextPatient();
        eq.callNextPatient();
        eq.callNextPatient();
    }
}