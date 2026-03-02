import java.util.Stack;

public class Bai03 {
    static class MedicationProcessChecker {
        private Stack<String> stack = new Stack<>();

        public boolean checkProcess(String[] actions) {

            reset();

            System.out.println("Bat dau kiem tra quy trinh...\n");
            for (int i = 0; i < actions.length; i++) {

                String action = actions[i];

                if (action.equals("PUSH")) {
                    stack.push("Thuoc");
                    System.out.println("Buoc " + (i + 1) + ": PUSH -> Phat thuoc");
                }
                else if (action.equals("POP")) {

                    if (stack.isEmpty()) {
                        System.out.println("Buoc " + (i + 1) + ": POP -> Loi! Khong the hoan tat khi chua phat thuoc.");
                        return false;
                    }

                    stack.pop();
                    System.out.println("Buoc " + (i + 1) + ": POP -> Hoan tat phat thuoc");
                }
                else {
                    System.out.println("Buoc " + (i + 1) + ": Hanh dong khong hop le!");
                    return false;
                }
            }
            if (!stack.isEmpty()) {
                System.out.println("\nLoi! Ket thuc ca truc nhung van con thuoc chua hoan tat.");
                return false;
            }

            System.out.println("\nQuy trinh hop le! Ca truc hoan tat dung trinh tu.");
            return true;
        }

        public void reset() {
            stack.clear();
        }
    }
    public static void main(String[] args) {

        MedicationProcessChecker checker = new MedicationProcessChecker();

        // Truong hop hop le
        String[] actions1 = {"PUSH", "PUSH", "POP", "POP"};
        System.out.println("Kiem tra truong hop 1");
        checker.checkProcess(actions1);

        System.out.println("\n-----------------------------\n");

        // Truong hop sai
        String[] actions2 = {"PUSH", "POP", "POP"};
        System.out.println("Kiem tra truong hop 2");
        checker.checkProcess(actions2);

        System.out.println("\n-----------------------------\n");

        // Truong hop sai (chua hoan tat het)
        String[] actions3 = {"PUSH", "PUSH", "POP"};
        System.out.println(" kiem tra truong hop 3");
        checker.checkProcess(actions3);
    }
}