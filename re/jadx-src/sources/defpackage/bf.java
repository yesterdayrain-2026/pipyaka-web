package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bf.class */
public final class bf {
    public static bo a;
    private static int b;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static int l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static l f320a;
    private static int m;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f321a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static int f317a = -8;
    private static int c = 39;
    private static int d = 15;
    private static int e = 1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static k f318a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static k f319b = null;

    public static void a(l lVar) {
        f320a = lVar;
        try {
            f318a = new k(Image.createImage("/menu/keyboard.png"));
            f319b = new k(Image.createImage("/menu/keyb2.png"), 65, 37);
        } catch (Exception unused) {
        }
    }

    public static void a(int i2) {
        int gameAction = w.a.getGameAction(i2);
        boolean z = false;
        String strSubstring = a.f489a;
        if (gameAction == 1 || i2 == 50) {
            if (b == 39) {
                b = 35;
            } else {
                int i3 = b - 10;
                b = i3;
                if (i3 < 0) {
                    b = 0;
                }
            }
        } else if (gameAction == 6 || i2 == 56) {
            if (b == 29) {
                b = 38;
            } else {
                int i4 = b + 10;
                b = i4;
                if (i4 > c) {
                    b = c;
                }
            }
        } else if (gameAction == 2 || i2 == 52) {
            if (b == 39) {
                b = 31;
            } else if (b == 0) {
                b = 1;
            } else {
                int i5 = b - 1;
                b = i5;
                if (i5 < 0) {
                    b = 0;
                }
            }
        } else if (gameAction == 5 || i2 == 54) {
            if (b == 38) {
                b = 30;
            } else {
                int i6 = b + 1;
                b = i6;
                if (i6 > c) {
                    b = c;
                }
            }
        } else if (gameAction == 8 || i2 == 53) {
            if (b == 0) {
                z = true;
            } else if (b == 30) {
                if (strSubstring.length() >= e) {
                    f320a.c(true);
                    return;
                }
            } else if ((strSubstring.length() < d || f320a.f665r != 33) && (!f321a || b <= 10)) {
                strSubstring = strSubstring.concat(new StringBuffer().append("_1234567890qwertyuiopasdfghjkl_zxcvbnm- ".charAt(b)).append("").toString());
            }
        } else if (i2 == f317a) {
            z = true;
        } else if (i2 == be.C || i2 == be.D || i2 == be.E || i2 == be.F) {
            f320a.c(false);
            return;
        }
        b();
        if (z && strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (strSubstring.equals("") || f320a.f665r != 33) {
            a.f489a = strSubstring;
        } else if (strSubstring.length() == 1) {
            a.f489a = strSubstring.toUpperCase();
        } else {
            a.f489a = new StringBuffer().append(strSubstring.substring(0, 1).toUpperCase()).append(strSubstring.substring(1, strSubstring.length())).toString();
        }
    }

    public static void a(bo boVar, boolean z) {
        a = boVar;
        f321a = z;
        int iB = be.f273d > 132 ? ((be.f273d - f318a.d) - a.b()) / 3 : (((be.f273d - f318a.d) - a.b()) + 20) / 3;
        f320a.f659n += iB;
        p = (be.f273d - f318a.d) - iB;
        o = (be.f272c - f318a.c) / 2;
        n = be.f273d;
        m = o;
        q = 0;
        r = 0;
        b = 1;
        b();
        f = h;
        g = i;
    }

    private static void b() {
        int i2 = p;
        int i3 = o;
        int i4 = i3;
        l = 0;
        if (b > 0 && b <= 10) {
            i4 = i3 + ((b - 1) * 13);
            i2 += 13;
        } else if (b >= 11 && b <= 20) {
            i4 = i3 + ((b - 11) * 13);
            i2 += 26;
        } else if (b >= 21 && b <= 29) {
            i4 = i3 + ((b - 21) * 13) + 3;
            i2 += 39;
        } else if (b >= 31 && b <= 38) {
            i4 = i3 + ((b - 31) * 13) + 6;
            i2 += 52;
        } else if (b == 30) {
            i4 = i3 + 104 + 7;
            i2 += 39;
            l = 3;
        } else if (b == 39) {
            i4 = i3 + ((b - 36) * 13);
            i2 += 66;
            l = 1;
        } else if (b == 0) {
            i4 = i3 + 104;
            i2--;
            l = 2;
        }
        h = i4 - 4;
        i = i2 - 1;
        j = Math.abs(f - h) / 3;
        k = Math.abs(g - i) / 3;
        if (o < 0) {
            r = (((be.f272c / 2) - h) * 24) / (be.f272c / 2);
        }
    }

    public static void a(Graphics graphics) {
        f318a.a = 0;
        f318a.a(m + q, n);
        f318a.a(graphics);
        f319b.a = l;
        f319b.a(f + q, g);
        f319b.a(graphics);
    }

    public static void a() {
        m = (o + m) / 2;
        n = (p + n) / 2;
        q = ((q * 3) + r) / 4;
        if (f < h) {
            int i2 = f + j;
            f = i2;
            if (i2 >= h) {
                f = h;
            }
        } else if (f > h) {
            int i3 = f - j;
            f = i3;
            if (i3 <= h) {
                f = h;
            }
        }
        if (g < i) {
            int i4 = g + k;
            g = i4;
            if (i4 >= i) {
                g = i;
                return;
            }
            return;
        }
        if (g > i) {
            int i5 = g - k;
            g = i5;
            if (i5 <= i) {
                g = i;
            }
        }
    }
}
