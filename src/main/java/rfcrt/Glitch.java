package rfcrt;

import net.minecraft.client.gui.GuiGraphics;

/** Red blocks that look like a badly compressed JPEG. */
public final class Glitch {
    private static final int[] REDS = {0x8A0000, 0xC01010, 0x5A0008, 0xE03020};

    public static void draw(GuiGraphics g, int x, int y, int w, int h, int chance) {
        long frame = System.currentTimeMillis() / 350;
        for (int by = 0; by < h; by += 4) {
            for (int bx = 0; bx < w; bx += 4) {
                int r = hash(x + bx, y + by);
                if ((r & 15) == 0) r = hash(r, (int) frame); // a few blocks flicker
                if (Math.floorMod(r, 100) >= chance) continue;
                int color = ((60 + ((r >>> 8) & 63)) << 24) | REDS[(r >>> 16) & 3];
                int bw = 2 + ((r >>> 20) & 1) * 4;
                g.fill(x + bx, y + by, x + Math.min(w, bx + bw), y + Math.min(h, by + 2 + ((r >>> 22) & 2)), color);
            }
        }
    }

    private static int hash(int a, int b) {
        int h = a * 73428767 ^ b * 912931;
        h ^= h >>> 13;
        h *= 1274126177;
        return h ^ (h >>> 16);
    }
}
