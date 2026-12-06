/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class w
extends Canvas {
    public static w a;
    public static Display a;
    private static boolean f;
    public static boolean a;
    public static long a;
    public static boolean b;
    public static int a;
    public static int b;
    public static int c;
    public static boolean c;
    public static boolean d;
    private static int d;
    public boolean e;
    private int e = 0;
    private static boolean g;
    private static int f;
    private static int g;
    private static int h;

    public w() {
        try {
            a = Display.getDisplay((MIDlet)midlet.inst);
            a.setCurrent((Displayable)this);
            f = true;
            this.setFullScreenMode(true);
            this.a();
            a = this.hasPointerEvents();
            a = this;
            return;
        }
        catch (Exception exception) {
            midlet.inst.exit();
            return;
        }
    }

    public final void paint(Graphics graphics) {
        if (this.e) {
            return;
        }
        this.e = true;
        graphics.setFont(be.a);
        if (be.a == 0 && be.a != null) {
            be.a.a(graphics);
            be.a.g();
        } else if (be.a == 1 && be.a != null) {
            be.a.a(graphics);
        } else if (be.a == 2) {
            t.a(graphics);
        } else {
            w.a(graphics);
        }
        this.e = false;
    }

    public static void a(Graphics graphics) {
        be.b();
        graphics.setColor(0);
        graphics.fillRect(0, 0, be.c, be.d);
        if (be.b > 0) {
            if (l.e != null) {
                int n2;
                l.e.a = n2 = be.b * 12 / be.a[be.l ? 0 : 1];
                l.e.a(be.c - l.e.c - 12, 12);
                l.e.a(graphics);
                if (be.p && bi.c()) {
                    String string = "" + (be.e + 1);
                    be.a.a(graphics, string, be.c - (l.e.c >> 1) - 12, (l.e.d - be.a.a() >> 1) + 12, -1, 2);
                }
                return;
            }
            if (l.d != null) {
                l.d.a = d % 12;
                l.d.a(be.c - l.d.c - 12, 12);
                l.d.a(graphics);
                ++d;
                if (be.p && bi.c()) {
                    String string = "" + (be.e + 1);
                    be.a.a(graphics, string, be.c - (l.d.c >> 1) - 12, (l.d.d - be.a.a() >> 1) + 12, -1, 2);
                }
            }
        }
    }

    public final void keyPressed(int n2) {
        if (f) {
            if (n2 == -20) {
                n2 = be.D;
            }
            if (n2 == -21) {
                return;
            }
            if (be.a == 0 && be.a != null) {
                be.a.b(n2);
                return;
            }
            if (be.a == 1 && be.a != null) {
                be.a.d(n2);
                return;
            }
            if (be.a == 2) {
                t.a(n2);
            }
        }
    }

    public final void keyReleased(int n2) {
        if (n2 == -20) {
            n2 = be.D;
        }
        if (n2 == -21) {
            return;
        }
        if (be.a == 0 && be.a != null) {
            be.a.c(n2);
            return;
        }
        if (be.a == 1 && be.a != null) {
            be.a.e(n2);
        }
    }

    public final void pointerPressed(int n2, int n3) {
        if (a) {
            f = n2;
            g = n3;
            if (b) {
                a = bi.a + 50L;
                b = false;
                b = 0;
                a = 2;
                c = -1;
            }
            int n4 = 0;
            if (be.a == 0 || be.a == 1 && be.a.r == 34) {
                if (n2 >= bi.a[0] && n2 <= bi.a[0] + be.c / 2 && n3 >= bi.b[0] && n3 <= 2 * bi.b[0] - bi.b[1]) {
                    if (be.a == 1 && be.a.r == 34) {
                        n4 = be.K;
                        c = -2;
                    } else {
                        n4 = 48;
                        c = !c ? 4 : 0;
                    }
                } else if (!bi.c() && n2 >= bi.a[1] && n2 <= bi.a[1] + be.c / 2 && n3 >= bi.b[1] && n3 <= bi.b[0]) {
                    if (be.a == 1 && be.a.r == 34) {
                        n4 = be.K;
                        c = -2;
                    } else {
                        n4 = 57;
                        c = 1;
                    }
                } else if (n2 >= bi.a[2] && n2 <= bi.a[2] + be.c / 2 && n3 >= bi.b[2] && n3 <= bi.b[2] + bi.b[0] - bi.b[1]) {
                    if (be.a == 1 && be.a.r == 34) {
                        n4 = be.K;
                        c = -2;
                    } else {
                        n4 = 42;
                        c = 2;
                    }
                } else if (n2 >= bi.a[3] && n2 <= bi.a[3] + be.c / 2 && n3 >= bi.b[3] && n3 <= bi.b[3] + bi.b[0] - bi.b[1]) {
                    if (be.a == 1 && be.a.r == 34 && n2 >= bi.f && n2 <= bi.f + bi.h && n3 >= bi.g && n3 <= bi.g + bi.i) {
                        n4 = be.K;
                        c = -2;
                    } else {
                        n4 = 35;
                        c = 3;
                    }
                } else if (be.a == 1 && be.a.r == 34) {
                    n4 = be.K;
                    c = -2;
                }
            }
            if (be.a == 1) {
                for (int i2 = 0; i2 < be.a.a.length; ++i2) {
                    bo bo2 = be.a.a[i2];
                    if (bo2 == null || !bo2.b() || bo2.d() || bo2.h == 54 || bo2.g > be.a.m) continue;
                    if (n2 >= bo2.c && n2 <= bo2.c + bo2.a() && n3 >= bo2.d && n3 <= bo2.d + bo2.b()) {
                        if (bo2.g == be.a.o) {
                            n4 = be.K;
                            break;
                        }
                        be.a.b(bo2.g);
                        n4 = 0;
                        break;
                    }
                    if (n2 >= bo2.c - be.a.p && n2 <= bo2.c && n3 >= bo2.d && n3 <= bo2.d + bo2.b() && (be.a != 1 || be.a.r != 34)) {
                        if (bo2.g != be.a.o) continue;
                        n4 = be.H;
                        break;
                    }
                    if (n2 >= bo2.c + bo2.a() && n2 <= bo2.c + bo2.a() + be.a.p && n3 >= bo2.d && n3 <= bo2.d + bo2.b() && (be.a != 1 || be.a.r != 34)) {
                        if (bo2.g != be.a.o) continue;
                        n4 = be.J;
                        break;
                    }
                    if (n2 >= bo2.c && n2 <= bo2.c + bo2.a() && n3 >= bo2.d - be.a.q && n3 <= bo2.d && (be.a != 1 || be.a.r != 34)) {
                        if (bo2.g != be.a.o) continue;
                        n4 = be.I;
                        break;
                    }
                    if (n2 < bo2.c || n2 > bo2.c + bo2.a() || n3 < bo2.d + bo2.b() || n3 > bo2.d + bo2.b() + be.a.q || be.a == 1 && be.a.r == 34 || bo2.g != be.a.o) continue;
                    n4 = be.G;
                    break;
                }
            }
            this.e = n4;
            if (this.e != 0) {
                this.keyPressed(this.e);
            }
        }
    }

    public final void pointerReleased(int n2, int n3) {
        if (a) {
            if (this.e != 0) {
                this.keyReleased(this.e);
            }
            g = false;
            h = 0;
        }
    }

    public final void pointerDragged(int n2, int n3) {
        Object var3_3 = null;
        if (bi._a1()) {
            return;
        }
        if (a) {
            int n4 = n2 - f;
            int n5 = n3 - g;
            if (!(g || n4 == 0 && n5 == 0 || (h += Math.abs(n4) + Math.abs(n5)) <= 25)) {
                g = true;
                h = 0;
            }
            f = n2;
            g = n3;
        }
    }

    public static void a(int n2, int n3) {
        if (be.k && !d && n3 == be.a) {
            try {
                a.vibrate(n2);
                return;
            }
            catch (Exception exception) {}
        }
    }

    public final void a() {
        be.c = this.getWidth();
        be.d = this.getHeight();
    }

    public final void showNotify() {
        if (!d || be.d) {
            return;
        }
        d = false;
        if (be.a != null) {
            be.a.f();
        }
        if (be.a == 0) {
            be.a.a(false, false);
        }
    }

    public final void hideNotify() {
        if (d || be.d) {
            return;
        }
        d = true;
        if (be.a != null) {
            be.a.e();
        }
        if (be.a == 0 && be.a != null) {
            be.a.a();
        }
    }

    static {
        a = false;
        a = 0L;
        b = true;
        a = 3;
        b = 0;
        c = -1;
        c = false;
        d = false;
        d = 0;
        g = false;
    }
}

