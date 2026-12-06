package defpackage;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:w.class */
public final class w extends Canvas {
    public static w a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Display f735a;
    private static boolean f;
    public boolean e = false;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private int f742e = 0;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static int f743f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static int f744g;
    private static int h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f736a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static long f737a = 0;
    public static boolean b = true;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f738a = 3;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int f739b = 0;
    public static int c = -1;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static boolean f740c = false;
    public static boolean d = false;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int f741d = 0;
    private static boolean g = false;

    public w() {
        try {
            Display display = Display.getDisplay(midlet.inst);
            f735a = display;
            display.setCurrent(this);
            f = true;
            setFullScreenMode(true);
            a();
            f736a = hasPointerEvents();
            a = this;
        } catch (Exception unused) {
            midlet.inst.exit();
        }
    }

    public final void paint(Graphics graphics) {
        if (this.e) {
            return;
        }
        this.e = true;
        graphics.setFont(be.f274a);
        if (be.f262a == 0 && be.f269a != null) {
            be.f269a.a(graphics);
            be.f269a.g();
        } else if (be.f262a == 1 && be.f270a != null) {
            be.f270a.a(graphics);
        } else if (be.f262a == 2) {
            t.a(graphics);
        } else {
            a(graphics);
        }
        this.e = false;
    }

    public static void a(Graphics graphics) {
        be.b();
        graphics.setColor(0);
        graphics.fillRect(0, 0, be.f272c, be.f273d);
        if (be.f266b > 0) {
            if (l.f633e != null) {
                l.f633e.a = (be.f266b * 12) / be.f267a[be.f288l ? (char) 0 : (char) 1];
                l.f633e.a((be.f272c - l.f633e.c) - 12, 12);
                l.f633e.a(graphics);
                if (be.f309p && bi.m91c()) {
                    be.f271a.a(graphics, new StringBuffer().append("").append(be.f294e + 1).toString(), (be.f272c - (l.f633e.c >> 1)) - 12, ((l.f633e.d - be.f271a.m1a()) >> 1) + 12, -1, 2);
                    return;
                }
                return;
            }
            if (l.f632d != null) {
                l.f632d.a = f741d % 12;
                l.f632d.a((be.f272c - l.f632d.c) - 12, 12);
                l.f632d.a(graphics);
                f741d++;
                if (be.f309p && bi.m91c()) {
                    be.f271a.a(graphics, new StringBuffer().append("").append(be.f294e + 1).toString(), (be.f272c - (l.f632d.c >> 1)) - 12, ((l.f632d.d - be.f271a.m1a()) >> 1) + 12, -1, 2);
                }
            }
        }
    }

    public final void keyPressed(int i) throws ClassNotFoundException {
        if (f) {
            if (i == -20) {
                i = be.D;
            }
            if (i == -21) {
                return;
            }
            if (be.f262a == 0 && be.f269a != null) {
                be.f269a.b(i);
                return;
            }
            if (be.f262a == 1 && be.f270a != null) {
                be.f270a.m124d(i);
            } else if (be.f262a == 2) {
                t.a(i);
            }
        }
    }

    public final void keyReleased(int i) {
        if (i == -20) {
            i = be.D;
        }
        if (i == -21) {
            return;
        }
        if (be.f262a == 0 && be.f269a != null) {
            be.f269a.c(i);
        } else {
            if (be.f262a != 1 || be.f270a == null) {
                return;
            }
            be.f270a.e(i);
        }
    }

    public final void pointerPressed(int i, int i2) throws ClassNotFoundException {
        if (f736a) {
            f743f = i;
            f744g = i2;
            if (b) {
                f737a = bi.f355a + 50;
                b = false;
                f739b = 0;
                f738a = 2;
                c = -1;
            }
            int i3 = 0;
            if (be.f262a == 0 || (be.f262a == 1 && be.f270a.f665r == 34)) {
                if (i < bi.f398a[0] || i > bi.f398a[0] + (be.f272c / 2) || i2 < bi.f399b[0] || i2 > (2 * bi.f399b[0]) - bi.f399b[1]) {
                    if (bi.m91c() || i < bi.f398a[1] || i > bi.f398a[1] + (be.f272c / 2) || i2 < bi.f399b[1] || i2 > bi.f399b[0]) {
                        if (i < bi.f398a[2] || i > bi.f398a[2] + (be.f272c / 2) || i2 < bi.f399b[2] || i2 > (bi.f399b[2] + bi.f399b[0]) - bi.f399b[1]) {
                            if (i < bi.f398a[3] || i > bi.f398a[3] + (be.f272c / 2) || i2 < bi.f399b[3] || i2 > (bi.f399b[3] + bi.f399b[0]) - bi.f399b[1]) {
                                if (be.f262a == 1 && be.f270a.f665r == 34) {
                                    i3 = be.K;
                                    c = -2;
                                }
                            } else if (be.f262a != 1 || be.f270a.f665r != 34 || i < bi.f400f || i > bi.f400f + bi.f402h || i2 < bi.f401g || i2 > bi.f401g + bi.f403i) {
                                i3 = 35;
                                c = 3;
                            } else {
                                i3 = be.K;
                                c = -2;
                            }
                        } else if (be.f262a == 1 && be.f270a.f665r == 34) {
                            i3 = be.K;
                            c = -2;
                        } else {
                            i3 = 42;
                            c = 2;
                        }
                    } else if (be.f262a == 1 && be.f270a.f665r == 34) {
                        i3 = be.K;
                        c = -2;
                    } else {
                        i3 = 57;
                        c = 1;
                    }
                } else if (be.f262a == 1 && be.f270a.f665r == 34) {
                    i3 = be.K;
                    c = -2;
                } else {
                    i3 = 48;
                    c = !f740c ? 4 : 0;
                }
            }
            if (be.f262a == 1) {
                for (int i4 = 0; i4 < be.f270a.f658a.length; i4++) {
                    bo boVar = be.f270a.f658a[i4];
                    if (boVar != null && boVar.m104b() && !boVar.m109d() && boVar.h != 54 && boVar.g <= be.f270a.f657m) {
                        if (i >= boVar.c && i <= boVar.c + boVar.a() && i2 >= boVar.d && i2 <= boVar.d + boVar.b()) {
                            if (boVar.g == be.f270a.f660o) {
                                i3 = be.K;
                                break;
                            } else {
                                be.f270a.b(boVar.g);
                                i3 = 0;
                                break;
                            }
                        }
                        if (i >= boVar.c - be.f270a.f663p && i <= boVar.c && i2 >= boVar.d && i2 <= boVar.d + boVar.b() && (be.f262a != 1 || be.f270a.f665r != 34)) {
                            if (boVar.g == be.f270a.f660o) {
                                i3 = be.H;
                                break;
                            }
                        } else if (i >= boVar.c + boVar.a() && i <= boVar.c + boVar.a() + be.f270a.f663p && i2 >= boVar.d && i2 <= boVar.d + boVar.b() && (be.f262a != 1 || be.f270a.f665r != 34)) {
                            if (boVar.g == be.f270a.f660o) {
                                i3 = be.J;
                                break;
                            }
                        } else if (i >= boVar.c && i <= boVar.c + boVar.a() && i2 >= boVar.d - be.f270a.f664q && i2 <= boVar.d && (be.f262a != 1 || be.f270a.f665r != 34)) {
                            if (boVar.g == be.f270a.f660o) {
                                i3 = be.I;
                                break;
                            }
                        } else {
                            if (i >= boVar.c && i <= boVar.c + boVar.a() && i2 >= boVar.d + boVar.b() && i2 <= boVar.d + boVar.b() + be.f270a.f664q && ((be.f262a != 1 || be.f270a.f665r != 34) && boVar.g == be.f270a.f660o)) {
                                i3 = be.G;
                                break;
                            }
                        }
                    }
                }
            }
            this.f742e = i3;
            if (this.f742e != 0) {
                keyPressed(this.f742e);
            }
        }
    }

    public final void pointerReleased(int i, int i2) {
        if (f736a) {
            if (this.f742e != 0) {
                keyReleased(this.f742e);
            }
            g = false;
            h = 0;
        }
    }

    public final void pointerDragged(int i, int i2) {
        if (!bi._a1() && f736a) {
            int i3 = i - f743f;
            int i4 = i2 - f744g;
            if (!g && (i3 != 0 || i4 != 0)) {
                int iAbs = h + Math.abs(i3) + Math.abs(i4);
                h = iAbs;
                if (iAbs > 25) {
                    g = true;
                    h = 0;
                }
            }
            f743f = i;
            f744g = i2;
        }
    }

    public static void a(int i, int i2) {
        if (be.f287k && !d && i2 == be.f262a) {
            try {
                f735a.vibrate(i);
            } catch (Exception unused) {
            }
        }
    }

    public final void a() {
        be.f272c = getWidth();
        be.f273d = getHeight();
    }

    public final void showNotify() {
        if (!d || be.f265d) {
            return;
        }
        d = false;
        if (be.f275a != null) {
            be.f275a.f();
        }
        if (be.f262a == 0) {
            be.f269a.a(false, false);
        }
    }

    public final void hideNotify() {
        if (d || be.f265d) {
            return;
        }
        d = true;
        if (be.f275a != null) {
            be.f275a.e();
        }
        if (be.f262a != 0 || be.f269a == null) {
            return;
        }
        be.f269a.a();
    }
}
