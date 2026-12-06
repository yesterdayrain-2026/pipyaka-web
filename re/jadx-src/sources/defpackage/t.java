package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:t.class */
public final class t {
    private static int l;
    private static int m;
    private static int n;
    private static int o;
    private static int p;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f718a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int f719b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static int f720c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static int f721d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Vector f722a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image[] f723a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Image[] f724b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static Image[] f725c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static Image[] f726d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static k[] f727a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image f728a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static k f729a;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static int f731f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static int f732g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static int f733h;
    private static int q;
    private static int r;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static boolean f734b;
    public static boolean a = false;
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = false;
    private static int i = 2;
    private static int j = 3 * i;
    private static boolean f = false;
    private static int k = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static int[] f713a = {2, 15, 31, 43, 53, 62, 72, 88, 99, 106, 116, 126, 130, 140, 9, 20, 28, 37, 45, 54, 64, 71, 119, 26, 43, 49, 61, 70, 83, 95, 107, 132};
    private static int[] b = {1, 5, 9, 11, 11, 10, 8, 8, 10, 12, 14, 15, 15, 14, 3, 6, 8, 10, 11, 11, 10, 9, 4, 8, 11, 11, 10, 8, 8, 9, 12, 5};

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int[] f714c = new int[f713a.length];

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[] f715d = new int[f713a.length];

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static int[] f716e = new int[f713a.length];

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static int[] f717f = new int[f713a.length];
    private static int[] g = new int[f713a.length];
    private static int[] h = {5, 4, 3, 1, 0, 0, 0, 0, -1, -3, -4, -5, 2, 1, 0, -1, -2};

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static int f730e = -1;

    public static void a() {
        new x().start();
    }

    public static void b() {
        int i2;
        int i3;
        int i4;
        try {
            f723a = new Image[5];
            f724b = new Image[3];
            f725c = new Image[3];
            for (int i5 = 0; i5 < 5; i5++) {
                f723a[i5] = Image.createImage(new StringBuffer().append("/intro/hills").append(i5 + 1).append(".png").toString());
                if (i5 < 3) {
                    f724b[i5] = Image.createImage(new StringBuffer().append("/intro/cloud_b").append(i5 + 1).append(".png").toString());
                    f725c[i5] = Image.createImage(new StringBuffer().append("/intro/cloud_s").append(i5 + 1).append(".png").toString());
                }
            }
            f726d = new Image[f713a.length];
            for (int i6 = 0; i6 < f713a.length; i6++) {
                f726d[i6] = Image.createImage(new StringBuffer().append("/intro/w").append(i6 + 1).append(".png").toString());
            }
            k[] kVarArr = new k[2];
            f727a = kVarArr;
            kVarArr[0] = new k(Image.createImage("/intro/leaf1.png"), 6, 6);
            f727a[1] = new k(Image.createImage("/intro/leaf2.png"), 8, 8);
            f728a = Image.createImage("/intro/star.png");
            f729a = be.a("intro/skip.png", 28, 28);
            l.f632d = be.a("menu/loading.png", 34, 34);
            l.g(0);
            while (true) {
                int i7 = i2;
                if (i7 >= be.f272c) {
                    break;
                }
                bb bbVar = new bb(0, i7 + be.f312a.nextInt((be.f272c / 8) + 20), f721d);
                f722a.addElement(bbVar);
                i2 = bbVar.b + bbVar.c;
            }
            while (true) {
                int i8 = i3;
                if (i8 >= be.f272c) {
                    break;
                }
                int height = ((f721d - f723a[0].getHeight()) - f724b[0].getHeight()) + 30;
                int i9 = height;
                if (height < 2) {
                    i9 = 2;
                }
                bb bbVar2 = new bb(1, i8 + be.f312a.nextInt(be.f272c / 5), be.f312a.nextInt(i9) - 30);
                f722a.addElement(bbVar2);
                i3 = bbVar2.b + bbVar2.c;
            }
            while (true) {
                int i10 = i4;
                if (i10 >= be.f272c) {
                    break;
                }
                int height2 = (f721d / 2) - f725c[0].getHeight();
                int i11 = height2;
                if (height2 < 2) {
                    i11 = 2;
                }
                bb bbVar3 = new bb(2, i10 + be.f312a.nextInt(be.f272c / 4), be.f312a.nextInt(i11) + (f721d / 2));
                f722a.addElement(bbVar3);
                i4 = bbVar3.b + bbVar3.c;
            }
        } catch (Exception unused) {
        }
        n = (be.f272c - l.f640b.getWidth()) / 2;
        o = (be.f273d - l.f640b.getHeight()) / 2;
        l = be.f272c * 10;
        m = be.f273d * 10;
        f731f = (be.f272c / 60) + 1;
        f732g = (be.f272c / 180) + 1;
        f733h = (be.f272c / 90) + 1;
        f722a = new Vector();
        f718a = 0;
        int i12 = (be.f273d << 1) / 3;
        f721d = i12;
        f720c = (-i12) * 10;
        f719b = 0;
        i2 = 0;
        i3 = 0;
        i4 = 0;
        for (int i13 = 0; i13 < be.f273d / 40; i13++) {
            int i14 = f721d - 20;
            int i15 = i14;
            if (i14 < 2) {
                i15 = 2;
            }
            f722a.addElement(new bb(3, be.f272c + be.f312a.nextInt(be.f272c / 2), be.f312a.nextInt(i15)));
        }
        f734b = true;
        c = true;
    }

    public static void c() {
        f722a.removeAllElements();
        f722a = null;
        for (int i2 = 0; i2 < f723a.length; i2++) {
            f723a[i2] = null;
        }
        f723a = null;
        for (int i3 = 0; i3 < f724b.length; i3++) {
            f724b[i3] = null;
        }
        f724b = null;
        for (int i4 = 0; i4 < f725c.length; i4++) {
            f725c[i4] = null;
        }
        f725c = null;
        for (int i5 = 0; i5 < f726d.length; i5++) {
            f726d[i5] = null;
        }
        f726d = null;
        for (int i6 = 0; i6 < f727a.length; i6++) {
            f727a[i6] = null;
        }
        f727a = null;
        f728a = null;
        f729a = null;
        System.gc();
    }

    public static void a(int i2) {
        if (be.e || a || !c || f718a <= 0 || f) {
            return;
        }
        if (d) {
            if (i2 == be.C || i2 == be.D || i2 == be.E || i2 == be.F) {
                e = true;
                return;
            }
            return;
        }
        if (i2 == be.C || i2 == be.E) {
            e = true;
            be.f285i = true;
            be.R = 50;
            be.f275a.a("/midi/music_menu.mid", 2);
            return;
        }
        if (i2 == be.D || i2 == be.F) {
            be.f285i = false;
            be.R = 0;
            be.f275a.d();
            e = true;
        }
    }

    public static void a(Graphics graphics) {
        bb bbVar;
        graphics.setColor(0);
        graphics.fillRect(0, 0, be.f272c, be.f273d);
        if (c) {
            if (f718a >= 0) {
                int i2 = f720c / 10;
                if (f721d + i2 > 0) {
                    for (int i3 = 0; i3 < f721d; i3 += 2) {
                        graphics.setColor(160 - ((i3 * 130) / f721d), 240 - ((i3 * 180) / f721d), 60 - ((i3 * 60) / f721d));
                        graphics.fillRect(0, ((f721d + i2) - i3) - 2, be.f272c, 2);
                    }
                }
                if (f722a != null) {
                    for (int i4 = 0; i4 < f722a.size(); i4++) {
                        bb bbVar2 = (bb) f722a.elementAt(i4);
                        if (bbVar2.a == 2) {
                            bbVar2.a(graphics);
                        }
                    }
                    for (int i5 = 0; i5 < f722a.size(); i5++) {
                        bb bbVar3 = (bb) f722a.elementAt(i5);
                        if (bbVar3.a == 1) {
                            bbVar3.a(graphics);
                        }
                    }
                    for (int i6 = 0; i6 < f722a.size(); i6++) {
                        bb bbVar4 = (bb) f722a.elementAt(i6);
                        if (bbVar4.a != 1 && bbVar4.a != 2) {
                            bbVar4.a(graphics);
                        }
                    }
                }
                if (f718a >= 2) {
                    for (int i7 = 0; i7 < f713a.length; i7++) {
                        graphics.drawImage(f726d[i7], f714c[i7] + f719b, (f715d[i7] / 100) + i2, 0);
                    }
                }
                if (!a && f718a > 0 && !be.e) {
                    try {
                        if (d) {
                            if (e && j < 3 * i) {
                                j++;
                            }
                            if (!e && j > 0) {
                                j--;
                            }
                            f729a.a = 6 + (j / i);
                        } else if (!f) {
                            if (e && j < 3 * i) {
                                j++;
                            }
                            if (!e && j > 0) {
                                j--;
                            }
                            f729a.a = 0 + (j / i);
                            f729a.a(2, (be.f273d - 2) - f729a.d);
                            f729a.a(graphics);
                            f729a.a = 3 + (j / i);
                        }
                        if (!f) {
                            f729a.a((be.f272c - 2) - f729a.c, (be.f273d - 2) - f729a.d);
                            f729a.a(graphics);
                        }
                        if (e && j >= (3 * i) - 1 && be.b) {
                            f = true;
                        }
                        if (e && j >= (3 * i) - 1 && ((!d || !a) && !be.b)) {
                            if (!a && d) {
                                a = true;
                            }
                            if (!d) {
                                d = true;
                            }
                            j = 3 * i;
                            e = false;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (a) {
                graphics.drawImage(l.f640b, l / 10, m / 10, 0);
                if (f718a == -1) {
                    int i8 = k + 1;
                    k = i8;
                    if (i8 > 11) {
                        k = 0;
                    }
                    l.f632d.a = k;
                    l.f632d.a((be.f272c - l.f632d.c) - 12, 12);
                    l.f632d.a(graphics);
                }
            }
            if (be.e || !c) {
                return;
            }
            if (f718a == -1) {
                be.g();
                return;
            }
            f719b -= f731f;
            if (f718a == 0) {
                int i9 = f720c + ((be.f273d / 30) - (((be.f273d * f720c) * 3) / (30 * f721d)));
                f720c = i9;
                if (i9 >= 0) {
                    f720c = 0;
                    f718a = 1;
                }
            }
            if (a) {
                if (f720c <= (-f721d) * 10) {
                    int i10 = l;
                    int i11 = m;
                    l = ((n * 10) + l) / 2;
                    m = ((o * 10) + m) / 2;
                    if (i10 == l && i11 == m) {
                        f718a = -1;
                        w.a.repaint();
                        return;
                    }
                } else {
                    f720c -= (be.f273d / 30) - (((be.f273d * f720c) << 1) / (15 * f721d));
                }
            }
            int i12 = -1;
            if (f722a != null) {
                int i13 = 0;
                while (i13 < f722a.size()) {
                    bb bbVar5 = (bb) f722a.elementAt(i13);
                    if (bbVar5.a == 1) {
                        bbVar5.b += f732g;
                    } else if (bbVar5.a == 2) {
                        bbVar5.b += f733h;
                    } else if (bbVar5.a == 3) {
                        bbVar5.b -= bbVar5.d;
                        bbVar5.e++;
                        if (bbVar5.e > 17) {
                            bbVar5.e = 0;
                        }
                    } else if (bbVar5.a == 4) {
                        bbVar5.e++;
                        if (bbVar5.e > 9) {
                            bbVar5.e = 0;
                        }
                    }
                    if (!(bbVar5.b + f719b >= (-bbVar5.c))) {
                        f722a.removeElementAt(i13);
                        i13--;
                        if (bbVar5.a == 1) {
                            int height = ((f721d - f723a[0].getHeight()) - f724b[0].getHeight()) + 30;
                            int i14 = height;
                            if (height < 2) {
                                i14 = 2;
                            }
                            f722a.addElement(new bb(1, be.f272c - f719b, be.f312a.nextInt(i14) - 30));
                        } else if (bbVar5.a == 2) {
                            int height2 = (f721d / 2) - f725c[0].getHeight();
                            int i15 = height2;
                            if (height2 < 2) {
                                i15 = 2;
                            }
                            f722a.addElement(new bb(2, be.f272c - f719b, be.f312a.nextInt(i15) + (f721d / 2)));
                        } else if (bbVar5.a == 3) {
                            int i16 = f721d - 20;
                            int i17 = i16;
                            if (i16 < 2) {
                                i17 = 2;
                            }
                            f722a.addElement(new bb(3, (be.f272c - f719b) + be.f312a.nextInt(be.f272c / 2), be.f312a.nextInt(i17)));
                        }
                    } else if (bbVar5.a == 0) {
                        i12 = i13;
                    }
                    i13++;
                }
                if (i12 != -1 && (bbVar = (bb) f722a.elementAt(i12)) != null && bbVar.a == 0 && bbVar.b + f719b + bbVar.c < be.f272c) {
                    f722a.addElement(new bb(0, (be.f272c - f719b) + be.f312a.nextInt((be.f272c / 8) + 20), f721d));
                }
            }
            if (f718a == 2 || f718a == 4 || f718a == 6) {
                boolean z = false;
                for (int i18 = q; i18 < q + r; i18++) {
                    if (f717f[i18] != 0) {
                        z = true;
                        int[] iArr = f715d;
                        int i19 = i18;
                        iArr[i19] = iArr[i19] + f716e[i18];
                        int[] iArr2 = f717f;
                        int i20 = i18;
                        iArr2[i20] = iArr2[i20] - 1;
                    } else if (g[i18] < h.length) {
                        z = true;
                        int[] iArr3 = f715d;
                        int i21 = i18;
                        iArr3[i21] = iArr3[i21] - (h[g[i18]] * 100);
                        int[] iArr4 = g;
                        int i22 = i18;
                        iArr4[i22] = iArr4[i22] + 1;
                    }
                }
                if (z) {
                    return;
                }
                if (a) {
                    f718a = 10;
                } else {
                    f718a++;
                }
            }
        }
    }

    public static void b(int i2) {
        int i3 = 240 - be.f272c;
        int i4 = i3 > 0 ? i3 / 10 : 0;
        if (f718a == 2) {
            p = i4 + 21;
            q = 0;
            r = 14;
        } else if (f718a == 4) {
            if (i4 >= 2) {
                i4 -= 2;
            }
            p = i4 + 17;
            q = 14;
            r = 9;
        } else if (f718a == 6) {
            p = i4 + 19;
            q = 23;
            r = 9;
        }
        for (int i5 = q; i5 < q + r; i5++) {
            f714c[i5] = i2 + f713a[i5];
            int height = (f721d - b[i5]) - f726d[i5].getHeight();
            if (i5 == 22 || i5 == 31) {
                f717f[i5] = 0;
                g[i5] = h.length;
                f715d[i5] = height;
            } else {
                f715d[i5] = (-f726d[i5].getHeight()) - (20 * (i5 - q));
                f714c[i5] = i2 + f713a[i5];
                f717f[i5] = p + be.f312a.nextInt(7);
                f716e[i5] = ((height - f715d[i5]) * 100) / f717f[i5];
            }
            int[] iArr = f715d;
            int i6 = i5;
            iArr[i6] = iArr[i6] * 100;
        }
    }
}
