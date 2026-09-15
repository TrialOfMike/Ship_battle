package net.shipbattle.ship;

import java.security.PublicKey;

public class Ship {
    public String pos;
    public String dir;
    public byte len;
    public String[] all_pos;

    public Ship(String pos, String dir, byte len) {
        this.pos = pos;
        this.dir = dir;
        this.len = len;
    }
}
