public class PassiveFailoverDemo {
    private boolean activeServiceRunning = true;

    public void simulateFailover() {
        if (!activeServiceRunning) {
            System.out.println("Active service down. Switching to passive...");
            startPassiveService();
        } else {
            System.out.println("Active service running normally.");
        }
    }

    public void killActiveService() {
        activeServiceRunning = false;
        System.out.println("Active service killed.");
    }

    private void startPassiveService() {
        System.out.println("Passive service started. Orders now processed by backup.");
    }

    public static void main(String[] args) {
        PassiveFailoverDemo demo = new PassiveFailoverDemo();
        demo.simulateFailover(); // normal
        demo.killActiveService(); // simulate crash
        demo.simulateFailover(); // failover
    }
}

