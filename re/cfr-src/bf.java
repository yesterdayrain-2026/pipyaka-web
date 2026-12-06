/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bf {
    public static bo a;
    private static int a;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static int l;
    private static k a;
    private static k b;
    private static l a;
    private static int m;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static boolean a;

    public static void a(l l2) {
        a = l2;
        try {
            l2 = Image.createImage((String)"/menu/keyboard.png");
            a = new k((Image)l2);
            l2 = Image.createImage((String)"/menu/keyb2.png");
            b = new k((Image)l2, 65, 37);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(int n2) {
        int n3 = w.a.getGameAction(n2);
        boolean bl2 = false;
        String string = bf.a.a;
        if (n3 == 1 || n2 == 50) {
            if (b == 39) {
                b = 35;
            } else if ((b -= 10) < 0) {
                b = 0;
            }
        } else if (n3 == 6 || n2 == 56) {
            if (b == 29) {
                b = 38;
            } else if ((b += 10) > c) {
                b = c;
            }
        } else if (n3 == 2 || n2 == 52) {
            if (b == 39) {
                b = 31;
            } else if (b == 0) {
                b = 1;
            } else if (--b < 0) {
                b = 0;
            }
        } else if (n3 == 5 || n2 == 54) {
            if (b == 38) {
                b = 30;
            } else if (++b > c) {
                b = c;
            }
        } else if (n3 == 8 || n2 == 53) {
            if (b == 0) {
                bl2 = true;
            } else if (b == 30) {
                if (string.length() >= e) {
                    a.c(true);
                    return;
                }
            } else if (string.length() < d || bf.a.r != 33) {
                String string2 = "_1234567890qwertyuiopasdfghjkl_zxcvbnm- ";
                if (!a || b <= 10) {
                    string = string.concat(string2.charAt(b) + "");
                }
            }
        } else if (n2 == a) {
            bl2 = true;
        } else if (n2 == be.C || n2 == be.D || n2 == be.E || n2 == be.F) {
            a.c(false);
            return;
        }
        bf.b();
        if (bl2 && string.length() > 0) {
            string = string.substring(0, string.length() - 1);
        }
        if (string.equals("") || bf.a.r != 33) {
            bf.a.a = string;
            return;
        }
        if (string.length() == 1) {
            bf.a.a = string.toUpperCase();
            return;
        }
        bf.a.a = string.substring(0, 1).toUpperCase() + string.substring(1, string.length());
    }

    public static void a(bo bo2, boolean bl2) {
        a = bo2;
        a = bl2;
        int n2 = be.d > 132 ? (be.d - bf.a.d - a.b()) / 3 : (be.d - bf.a.d - a.b() + 20) / 3;
        bf.a.n += n2;
        p = be.d - bf.a.d - n2;
        o = (be.c - bf.a.c) / 2;
        n = be.d;
        m = o;
        q = 0;
        r = 0;
        b = 1;
        bf.b();
        f = h;
        g = i;
    }

    private static void b() {
        int n2;
        int n3 = p;
        int n4 = n2 = o;
        l = 0;
        if (b > 0 && b <= 10) {
            n4 = n2 + (b - 1) * 13;
            n3 += 13;
        } else if (b >= 11 && b <= 20) {
            n4 = n2 + (b - 11) * 13;
            n3 += 26;
        } else if (b >= 21 && b <= 29) {
            n4 = n2 + (b - 21) * 13 + 3;
            n3 += 39;
        } else if (b >= 31 && b <= 38) {
            n4 = n2 + (b - 31) * 13 + 6;
            n3 += 52;
        } else if (b == 30) {
            n4 = n2 + 104 + 7;
            n3 += 39;
            l = 3;
        } else if (b == 39) {
            n4 = n2 + (b - 36) * 13;
            n3 += 66;
            l = 1;
        } else if (b == 0) {
            n4 = n2 + 104;
            --n3;
            l = 2;
        }
        h = n4 - 4;
        i = n3 - 1;
        j = Math.abs(f - h) / 3;
        k = Math.abs(g - i) / 3;
        if (o < 0) {
            n3 = h;
            r = (be.c / 2 - n3) * 24 / (be.c / 2);
        }
    }

    public static void a(Graphics graphics) {
        bf.a.a = 0;
        a.a(m + q, n);
        a.a(graphics);
        bf.b.a = l;
        b.a(f + q, g);
        b.a(graphics);
    }

    public static void a() {
        m = (o + m) / 2;
        n = (p + n) / 2;
        q = (q * 3 + r) / 4;
        if (f < h) {
            if ((f += j) >= h) {
                f = h;
            }
        } else if (f > h && (f -= j) <= h) {
            f = h;
        }
        if (g < i) {
            if ((g += k) >= i) {
                g = i;
                return;
            }
        } else if (g > i && (g -= k) <= i) {
            g = i;
        }
    }

    static {
        a = -8;
        c = 39;
        d = 15;
        e = 1;
        a = null;
        b = null;
    }
}

