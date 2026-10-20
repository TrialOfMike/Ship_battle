package net.shipbattle.ship;

public class PosChecker {
    static final char[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    public static String[] getPoses(String pos, char dir, byte len, byte field) {
        char[] posArr = pos.toCharArray();
        String[] ret = new String[len];
        ret[0] = pos;

        int one = find(alphabet, posArr[1]);
        int two = posArr[0];

        for (byte x = 1; x <= len; x++) {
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
                new Exception().printStackTrace();
            if (checkAvailable(newPos, field)) {
                ret[x] = newPos;
            }
            else {
                new Exception().printStackTrace();
            }
        }
        return ret;
    }
    private static boolean checkAvailable(String _pos, byte len, String[]) {
        char[] pos = _pos.toCharArray();

        int one = find(alphabet, pos[0]);
        int two = pos[1];

        if (one <= len && two <= len)
            return true;
        return false;
    }

    private PosChecker() {}
    private static int find(char[] list, char val) {
        int idx = 0;
        for (Object elem : list) {
            if (elem.equals(val))
                return idx;
        }
        return -1;
    }
}
