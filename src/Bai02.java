import java.util.LinkedList;
import java.util.Queue;

public class Bai02 {
    static class Patient {
        private String id;
        private String name;
        private int age;

        public Patient(String id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public String toString() {
            return "ID: " + id + " | Ten: " + name + " | Tuoi: " + age;
        }
    }
    static class PatientQueue {
        private Queue<Patient> queue = new LinkedList<>();

        // enqueue
        public void addPatient(Patient p) {
            queue.offer(p);
            System.out.println("Da them benh nhan vao hang doi!");
            displayQueue();
        }

        // dequeue
        public Patient callNextPatient() {
            if (queue.isEmpty()) {
                System.out.println("Khong co benh nhan nao dang cho");
                return null;
            }
            Patient p = queue.poll();
            System.out.println("Dang kham: " + p);
            displayQueue();
            return p;
        }

        // peek
        public Patient peekNextPatient() {
            if (queue.isEmpty()) {
                System.out.println("Hang doi dang rong!");
                return null;
            }
            return queue.peek();
        }

        public boolean isEmpty() {
            return queue.isEmpty();
        }

        public void displayQueue() {
            if (queue.isEmpty()) {
                System.out.println("Danh sach benh nhan dang cho rong.");
                System.out.println("---------------------------");
                return;
            }

            System.out.println("=== Danh sach benh nhan dang cho (tu dau den cuoi) ===");
            for (Patient p : queue) {
                System.out.println(p);
            }
            System.out.println("---------------------------");
        }
    }
    public static void main(String[] args) {

        PatientQueue pq = new PatientQueue();
        // Them benh nhan
        pq.addPatient(new Patient("BN01", "Nguyen Van A", 25));
        pq.addPatient(new Patient("BN02", "Tran Thi B", 30));
        pq.addPatient(new Patient("BN03", "Le Van C", 40));

        // Xem benh nhan tiep theo
        System.out.println("Benh nhan sap duoc kham (peek): " + pq.peekNextPatient());
        System.out.println();

        // Goi kham
        pq.callNextPatient();
        pq.callNextPatient();

        // Kiem tra rong
        System.out.println("Hang doi co rong khong? " + pq.isEmpty());
    }
}