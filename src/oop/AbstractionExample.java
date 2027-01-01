package oop;

public class AbstractionExample {
    interface Browser {
        void open();
    }

    static class DemoBrowser implements Browser {
        public void open() {
            System.out.println("Opening demo browser");
        }
    }

    public static void main(String[] args) {
        Browser browser = new DemoBrowser();
        browser.open();
    }
}
