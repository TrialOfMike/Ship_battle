package net.shipbattle;

import net.shipbattle.ship.PosChecker;

class Exception extends RuntimeException {}

public class test {
    // ФАЙЛ ТЕСТА! НЕ УДАЛЯТЬ И НЕ ЗАПУСКАТЬ!
    public static void main(String[] args) {
        var app = new test();
        Runnable[] tests = new Runnable[] {app::poscheck};
        for (Runnable test : tests) {
            test.run();
        }
    }
    public void poscheck() {
        String[] poses = PosChecker.getPoses("A1", 'l', (byte) 4, (byte) 10);
        printList(poses);
    }
    static void printList(String[] list) {
        System.out.print("[");
        for (String s : list) {
            System.out.print(s + ", ");
        }
        System.out.println(']');
    }
}
