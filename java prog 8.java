public class CS extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Computer Science " + i);
        }
    }

    public static void main(String[] args) {
        CS c1 = new CS();
        IS i1 = new IS();

        c1.start();
        i1.start();
    }
}

class IS extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Information Science " + i);
        }
    }
}
