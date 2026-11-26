package net.shipbattle.ship;

import java.util.Scanner;

public class PosChecker {
    static final char[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    public static String[] getPoses(String pos, char dir, byte len, byte field) {
        System.out.println(pos);
        String[] ret = new String[len];
        ret[0] = pos;

        char[] posArr = pos.toCharArray();

        int one = find(alphabet, posArr[0]);
        int two = posArr[1] - '0';

        for (byte x = 1; x < len; x++) {
            String newPos = null;
            if (dir == 'u') {
                newPos = alphabet[one - 1] + String.valueOf(two);
                one--;
            } else if (dir == 'r') {
                newPos = alphabet[one] + String.valueOf(two + 1);
                two++;
            } else if (dir == 'd') {
                newPos = alphabet[one + 1] + String.valueOf(two);
                one++;
            } else if (dir == 'l') {
                newPos = alphabet[one] + String.valueOf(two - 1);
                two--;
            } else {
                new Exception().printStackTrace();
            }
            if (newPos == null)
                System.exit(1);

            if (checkAvailable(newPos, field)) {
                ret[x] = newPos;
            }
            else {
                System.exit(2);
            }
        }

        return ret;
    }
    private static boolean checkAvailable(String _pos, byte len) {
        char[] pos = _pos.toCharArray();

        int one = find(alphabet, pos[0]);
        int two = pos[1] - '0';

        return (one <= len && two <= len && one > 0 && two > 0);
    }

    private PosChecker() {}
    private static int find(char[] list, char val) {
        int idx = 0;
        for (char elem : list) {
            if (elem == val)
                return idx;
        }
        System.exit(3);
        return -1;
    }
}
