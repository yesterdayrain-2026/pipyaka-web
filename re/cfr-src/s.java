/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.TimerTask;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class s
extends TimerTask
implements Runnable {
    private int a = 45;
    private int b = 0;
    private int c = 50;
    private int d = 1;

    public final void a(int n2) {
        this.c = 50;
    }

    public static void a() {
        if (n.a != null) {
            for (int i2 = 0; i2 < n.a.size(); ++i2) {
                ((n)n.a.elementAt(i2)).b();
            }
        }
        n.a.removeAllElements();
        n.a = null;
    }

    public static void a(Graphics graphics) {
        if (n.a != null) {
            for (int i2 = 0; i2 < n.a.size(); ++i2) {
                ((n)n.a.elementAt(i2)).b(graphics);
            }
        }
    }

    public s(u u2) {
        n.a = new Vector();
    }

    public final void run() {
        int n2 = bi.c * 30;
        int n3 = bi.d * 30;
        if (bi.a % 3L == 0L) {
            this.a += this.b;
            if (this.a < 0) {
                this.a = 360;
            } else if (this.a > 360) {
                this.a = 0;
            }
            if (this.b == 0 && be.a(0, 140) == 0) {
                this.b = be.a(0, 3) - 1;
            } else if (this.b != 0 && be.a(0, 100) == 0) {
                this.b = 0;
            }
            this.c += this.d;
            if (this.c <= 30) {
                this.c = 30;
            } else if (this.c > 80) {
                this.c = 80;
            }
            if (this.d == 0 && be.a(0, 80) == 0) {
                this.d = be.a(0, 4) - 2;
            } else if (this.d != 0 && be.a(0, 20) == 0) {
                this.d = 0;
            }
        }
        for (int i2 = 0; i2 < n.a.size(); ++i2) {
            u u2 = (u)n.a.elementAt(i2);
            if (u2 == null) continue;
            if (!bi.a.b()) {
                if (bi.a % 5L == 0L) {
                    if (u2.a() > n2 * 100) {
                        u2.a(-u2.c * 100);
                    }
                    if (u2.b() > n3 * 100) {
                        u2.b(-u2.d * 100);
                    }
                    if (u2.a() < -u2.c * 100) {
                        u2.a(n2 * 100);
                    }
                    if (u2.b() < -u2.d * 100) {
                        u2.b(n3 * 100);
                    }
                }
                Double d2 = new Double((double)this.c / 100.0 * Math.sin((double)this.a / 360.0 * 6.0) * 100.0);
                Double d3 = new Double((double)this.c / 100.0 * Math.cos((double)this.a / 360.0 * 6.0) * 100.0);
                u2.b(u2.a() + d2.intValue(), u2.b() + d3.intValue());
            }
            u2.a();
        }
    }
}

