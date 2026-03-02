import java.util.Stack;

public class Bai01 {
    static class EditAction {
        private String description;
        private String time;
        public EditAction(String description, String time) {
            this.description = description;
            this.time = time;
        }
        public String getDescription() {
            return description;
        }
        public String getTime() {
            return time;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void setTime(String time) {
            this.time = time;
        }

        @Override
        public String toString() {
            return "Mo ta: " + description + " | Thoi gian: " + time;
        }
    }
    static class MedicalRecordHistory {
        private Stack<EditAction> history = new Stack<>();

        // push
        public void addEdit(EditAction action) {
            history.push(action);
            System.out.println("Da them chinh sua!");
            displayHistory();
        }

        // pop (Undo)
        public EditAction undoEdit() {
            if (history.isEmpty()) {
                System.out.println("Khong co chinh sua nao de Undo!");
                return null;
            }
            EditAction removed = history.pop();
            System.out.println("Da Undo: " + removed);
            displayHistory();
            return removed;
        }

        // peek
        public EditAction getLatestEdit() {
            if (history.isEmpty()) {
                System.out.println("Stack rong!");
                return null;
            }
            return history.peek();
        }

        public boolean isEmpty() {
            return history.isEmpty();
        }

        public void displayHistory() {
            if (history.isEmpty()) {
                System.out.println("Danh sach chinh sua dang rong.");
                return;
            }

            System.out.println("Lich su chinh sua (tu duoi len tren)");
            for (EditAction action : history) {
                System.out.println(action);
            }
            System.out.println("---------------------------");
        }
    }
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();
        // Them chinh sua
        history.addEdit(new EditAction("Them thong tin benh nhan", "20:00"));
        history.addEdit(new EditAction("Cap nhat chan doan", "20:05"));
        history.addEdit(new EditAction("Chinh sua don thuoc", "20:10"));
        // Xem chinh sua gan nhat
        System.out.println("Chinh sua gan nhat (peek): " + history.getLatestEdit());
        System.out.println();
        // Undo
        history.undoEdit();
        history.undoEdit();
        // Kiem tra Stack rong
        System.out.println("Stack co rong khong? " + history.isEmpty());
    }
}