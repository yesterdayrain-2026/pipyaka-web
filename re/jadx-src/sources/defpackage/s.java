package defpackage;

import java.util.TimerTask;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:s.class */
public final class s extends TimerTask implements Runnable {
    private int a = 45;
    private int b = 0;
    private int c = 50;
    private int d = 1;

    public final void a(int i) {
        this.c = 50;
    }

    public static void a() {
        if (n.a != null) {
            for (int i = 0; i < n.a.size(); i++) {
                ((n) n.a.elementAt(i)).m145b();
            }
        }
        n.a.removeAllElements();
        n.a = null;
    }

    public static void a(Graphics graphics) {
        if (n.a != null) {
            for (int i = 0; i < n.a.size(); i++) {
                ((n) n.a.elementAt(i)).b(graphics);
            }
        }
    }

    public s(u uVar) {
        n.a = new Vector();
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = bi.f460c * 30;
        int i2 = bi.f461d * 30;
        if (bi.f355a % 3 == 0) {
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
        for (int i3 = 0; i3 < n.a.size(); i3++) {
            u uVar = (u) n.a.elementAt(i3);
            if (uVar != null) {
                if (!bi.f341a.b()) {
                    if (bi.f355a % 5 == 0) {
                        if (uVar.a() > i * 100) {
                            uVar.a((-uVar.c) * 100);
                        }
                        if (uVar.b() > i2 * 100) {
                            uVar.b((-uVar.d) * 100);
                        }
                        if (uVar.a() < (-uVar.c) * 100) {
                            uVar.a(i * 100);
                        }
                        if (uVar.b() < (-uVar.d) * 100) {
                            uVar.b(i2 * 100);
                        }
                    }
                    uVar.b(uVar.a() + new Double((((double) this.c) / 100.0d) * Math.sin((((double) this.a) / 360.0d) * 6.0d) * 100.0d).intValue(), uVar.b() + new Double((((double) this.c) / 100.0d) * Math.cos((((double) this.a) / 360.0d) * 6.0d) * 100.0d).intValue());
                }
                uVar.mo144a();
            }
        }
    }
}
