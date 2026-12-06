/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class t {
    public static boolean a = false;
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = false;
    private static int i = 2;
    private static int j = 3 * i;
    private static boolean f = false;
    private static int k = 0;
    private static int l;
    private static int m;
    private static int n;
    private static int o;
    private static int[] a;
    private static int[] b;
    private static int[] c;
    private static int[] d;
    private static int[] e;
    private static int[] f;
    private static int[] g;
    private static int[] h;
    private static int p;
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static Vector a;
    public static Image[] a;
    public static Image[] b;
    public static Image[] c;
    private static Image[] d;
    public static k[] a;
    public static Image a;
    private static k a;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    private static int q;
    private static int r;
    public static boolean b;

    public static void a() {
        new x().start();
    }

    public static void b() {
        int n2;
        int n3;
        try {
            a = new Image[5];
            b = new Image[3];
            c = new Image[3];
            for (n3 = 0; n3 < 5; ++n3) {
                t.a[n3] = Image.createImage((String)("/intro/hills" + (n3 + 1) + ".png"));
                if (n3 >= 3) continue;
                t.b[n3] = Image.createImage((String)("/intro/cloud_b" + (n3 + 1) + ".png"));
                t.c[n3] = Image.createImage((String)("/intro/cloud_s" + (n3 + 1) + ".png"));
            }
            d = new Image[a.length];
            for (n3 = 0; n3 < a.length; ++n3) {
                t.d[n3] = Image.createImage((String)("/intro/w" + (n3 + 1) + ".png"));
            }
            k[] kArray = new k[2];
            a = kArray;
            kArray[0] = new k(Image.createImage((String)"/intro/leaf1.png"), 6, 6);
            t.a[1] = new k(Image.createImage((String)"/intro/leaf2.png"), 8, 8);
            a = Image.createImage((String)"/intro/star.png");
            a = be.a("intro/skip.png", 28, 28);
            l.d = be.a("menu/loading.png", 34, 34);
            l.g(0);
        }
        catch (Exception exception) {}
        n = (be.c - l.b.getWidth()) / 2;
        o = (be.d - l.b.getHeight()) / 2;
        l = be.c * 10;
        m = be.d * 10;
        f = be.c / 60 + 1;
        g = be.c / 180 + 1;
        h = be.c / 90 + 1;
        a = new Vector();
        a = 0;
        d = (be.d << 1) / 3;
        c = -d * 10;
        b = 0;
        n3 = 0;
        while (n3 < be.c) {
            bb bb2 = new bb(0, n3 + be.a.nextInt(be.c / 8 + 20), d);
            a.addElement(bb2);
            n3 = bb2.b + bb2.c;
        }
        n3 = 0;
        while (n3 < be.c) {
            n2 = d - a[0].getHeight() - b[0].getHeight() + 30;
            if (n2 < 2) {
                n2 = 2;
            }
            bb bb3 = new bb(1, n3 + be.a.nextInt(be.c / 5), be.a.nextInt(n2) - 30);
            a.addElement(bb3);
            n3 = bb3.b + bb3.c;
        }
        n3 = 0;
        while (n3 < be.c) {
            n2 = d / 2 - c[0].getHeight();
            if (n2 < 2) {
                n2 = 2;
            }
            bb bb4 = new bb(2, n3 + be.a.nextInt(be.c / 4), be.a.nextInt(n2) + d / 2);
            a.addElement(bb4);
            n3 = bb4.b + bb4.c;
        }
        for (n3 = 0; n3 < be.d / 40; ++n3) {
            n2 = d - 20;
            if (n2 < 2) {
                n2 = 2;
            }
            a.addElement(new bb(3, be.c + be.a.nextInt(be.c / 2), be.a.nextInt(n2)));
        }
        b = true;
        c = true;
    }

    public static void c() {
        int n2;
        a.removeAllElements();
        a = null;
        for (n2 = 0; n2 < a.length; ++n2) {
            t.a[n2] = null;
        }
        a = null;
        for (n2 = 0; n2 < b.length; ++n2) {
            t.b[n2] = null;
        }
        b = null;
        for (n2 = 0; n2 < c.length; ++n2) {
            t.c[n2] = null;
        }
        c = null;
        for (n2 = 0; n2 < d.length; ++n2) {
            t.d[n2] = null;
        }
        d = null;
        for (n2 = 0; n2 < a.length; ++n2) {
            t.a[n2] = null;
        }
        a = null;
        a = null;
        a = null;
        System.gc();
    }

    public static void a(int n2) {
        if (be.e || a || !c || a <= 0 || f) {
            return;
        }
        if (d) {
            if (n2 == be.C || n2 == be.D || n2 == be.E || n2 == be.F) {
                e = true;
                return;
            }
        } else {
            if (n2 == be.C || n2 == be.E) {
                e = true;
                be.i = true;
                be.R = 50;
                be.a.a("/midi/music_menu.mid", 2);
                return;
            }
            if (n2 == be.D || n2 == be.F) {
                be.i = false;
                be.R = 0;
                be.a.d();
                e = true;
            }
        }
    }

    public static void a(Graphics graphics) {
        bb bb2;
        int n2;
        graphics.setColor(0);
        graphics.fillRect(0, 0, be.c, be.d);
        if (!c) {
            return;
        }
        if (a >= 0) {
            int n3;
            n2 = c / 10;
            if (d + n2 > 0) {
                for (n3 = 0; n3 < d; n3 += 2) {
                    graphics.setColor(160 - n3 * 130 / d, 240 - n3 * 180 / d, 60 - n3 * 60 / d);
                    graphics.fillRect(0, d + n2 - n3 - 2, be.c, 2);
                }
            }
            if (a != null) {
                for (n3 = 0; n3 < a.size(); ++n3) {
                    bb2 = (bb)a.elementAt(n3);
                    if (bb2.a != 2) continue;
                    bb2.a(graphics);
                }
                for (n3 = 0; n3 < a.size(); ++n3) {
                    bb2 = (bb)a.elementAt(n3);
                    if (bb2.a != 1) continue;
                    bb2.a(graphics);
                }
                for (n3 = 0; n3 < a.size(); ++n3) {
                    bb2 = (bb)a.elementAt(n3);
                    if (bb2.a == 1 || bb2.a == 2) continue;
                    bb2.a(graphics);
                }
            }
            if (a >= 2) {
                for (n3 = 0; n3 < a.length; ++n3) {
                    graphics.drawImage(d[n3], c[n3] + b, d[n3] / 100 + n2, 0);
                }
            }
            if (!a && a > 0 && !be.e) {
                try {
                    if (d) {
                        if (e && j < 3 * i) {
                            ++j;
                        }
                        if (!e && j > 0) {
                            --j;
                        }
                        t.a.a = 6 + j / i;
                    } else if (!f) {
                        if (e && j < 3 * i) {
                            ++j;
                        }
                        if (!e && j > 0) {
                            --j;
                        }
                        t.a.a = 0 + j / i;
                        a.a(2, be.d - 2 - t.a.d);
                        a.a(graphics);
                        t.a.a = 3 + j / i;
                    }
                    if (!f) {
                        a.a(be.c - 2 - t.a.c, be.d - 2 - t.a.d);
                        a.a(graphics);
                    }
                    if (e && j >= 3 * i - 1 && be.b) {
                        f = true;
                    }
                    if (!(!e || j < 3 * i - 1 || d && a || be.b)) {
                        if (!a && d) {
                            a = true;
                        }
                        if (!d) {
                            d = true;
                        }
                        j = 3 * i;
                        e = false;
                    }
                }
                catch (Exception exception) {}
            }
        }
        if (a) {
            graphics.drawImage(l.b, l / 10, m / 10, 0);
            if (a == -1) {
                if (++k > 11) {
                    k = 0;
                }
                l.d.a = k;
                l.d.a(be.c - l.d.c - 12, 12);
                l.d.a(graphics);
            }
        }
        if (be.e || !c) {
            return;
        }
        if (a == -1) {
            be.g();
            return;
        }
        b -= f;
        if (a == 0 && (c += be.d / 30 - be.d * c * 3 / (30 * d)) >= 0) {
            c = 0;
            a = 1;
        }
        if (a) {
            if (c <= -d * 10) {
                int n4 = l;
                n2 = m;
                l = (n * 10 + l) / 2;
                m = (o * 10 + m) / 2;
                if (n4 == l && n2 == m) {
                    a = -1;
                    w.a.repaint();
                    return;
                }
            } else {
                c -= be.d / 30 - (be.d * c << 1) / (15 * d);
            }
        }
        n2 = -1;
        if (a != null) {
            bb bb3;
            for (int i2 = 0; i2 < a.size(); ++i2) {
                bb bb4;
                bb2 = bb4 = (bb)a.elementAt(i2);
                if (bb4.a == 1) {
                    bb2.b += g;
                } else if (bb2.a == 2) {
                    bb2.b += h;
                } else if (bb2.a == 3) {
                    bb2.b -= bb2.d;
                    ++bb2.e;
                    if (bb2.e > 17) {
                        bb2.e = 0;
                    }
                } else if (bb2.a == 4) {
                    ++bb2.e;
                    if (bb2.e > 9) {
                        bb2.e = 0;
                    }
                }
                if (!(bb2.b + b >= -bb2.c)) {
                    a.removeElementAt(i2);
                    --i2;
                    if (bb4.a == 1) {
                        int n5 = d - a[0].getHeight() - b[0].getHeight() + 30;
                        if (n5 < 2) {
                            n5 = 2;
                        }
                        a.addElement(new bb(1, be.c - b, be.a.nextInt(n5) - 30));
                        continue;
                    }
                    if (bb4.a == 2) {
                        int n6 = d / 2 - c[0].getHeight();
                        if (n6 < 2) {
                            n6 = 2;
                        }
                        a.addElement(new bb(2, be.c - b, be.a.nextInt(n6) + d / 2));
                        continue;
                    }
                    if (bb4.a != 3) continue;
                    int n7 = d - 20;
                    if (n7 < 2) {
                        n7 = 2;
                    }
                    a.addElement(new bb(3, be.c - b + be.a.nextInt(be.c / 2), be.a.nextInt(n7)));
                    continue;
                }
                if (bb4.a != 0) continue;
                n2 = i2;
            }
            if (n2 != -1 && (bb3 = (bb)a.elementAt(n2)) != null && bb3.a == 0 && bb3.b + b + bb3.c < be.c) {
                a.addElement(new bb(0, be.c - b + be.a.nextInt(be.c / 8 + 20), d));
            }
        }
        if (a == 2 || a == 4 || a == 6) {
            boolean bl2 = false;
            for (int i3 = q; i3 < q + r; ++i3) {
                if (f[i3] != 0) {
                    bl2 = true;
                    int n8 = i3;
                    d[n8] = d[n8] + e[i3];
                    int n9 = i3;
                    f[n9] = f[n9] - 1;
                    continue;
                }
                if (g[i3] >= h.length) continue;
                bl2 = true;
                int n10 = i3;
                d[n10] = d[n10] - h[g[i3]] * 100;
                int n11 = i3;
                g[n11] = g[n11] + 1;
            }
            if (!bl2) {
                if (a) {
                    a = 10;
                    return;
                }
                ++a;
            }
        }
    }

    public static void b(int n2) {
        int n3 = 240 - be.c;
        n3 = n3 > 0 ? (n3 /= 10) : 0;
        if (a == 2) {
            p = n3 + 21;
            q = 0;
            r = 14;
        } else if (a == 4) {
            if (n3 >= 2) {
                n3 -= 2;
            }
            p = n3 + 17;
            q = 14;
            r = 9;
        } else if (a == 6) {
            p = n3 + 19;
            q = 23;
            r = 9;
        }
        n3 = q;
        while (n3 < q + r) {
            t.c[n3] = n2 + a[n3];
            int n4 = d - b[n3] - d[n3].getHeight();
            if (n3 == 22 || n3 == 31) {
                t.f[n3] = 0;
                t.g[n3] = h.length;
                t.d[n3] = n4;
            } else {
                t.d[n3] = -d[n3].getHeight() - 20 * (n3 - q);
                t.c[n3] = n2 + a[n3];
                t.f[n3] = p + be.a.nextInt(7);
                t.e[n3] = (n4 - d[n3]) * 100 / f[n3];
            }
            int n5 = n3++;
            d[n5] = d[n5] * 100;
        }
    }

    static {
        a = new int[]{2, 15, 31, 43, 53, 62, 72, 88, 99, 106, 116, 126, 130, 140, 9, 20, 28, 37, 45, 54, 64, 71, 119, 26, 43, 49, 61, 70, 83, 95, 107, 132};
        b = new int[]{1, 5, 9, 11, 11, 10, 8, 8, 10, 12, 14, 15, 15, 14, 3, 6, 8, 10, 11, 11, 10, 9, 4, 8, 11, 11, 10, 8, 8, 9, 12, 5};
        c = new int[a.length];
        d = new int[a.length];
        e = new int[a.length];
        f = new int[a.length];
        g = new int[a.length];
        h = new int[]{5, 4, 3, 1, 0, 0, 0, 0, -1, -3, -4, -5, 2, 1, 0, -1, -2};
        e = -1;
    }
}

