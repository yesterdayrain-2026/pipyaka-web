/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class a {
    public String a;
    public String b;
    public String c;
    private static final char b = " ".charAt(0);
    private static final char c = "\n".charAt(0);
    public static final char a = "^".charAt(0);
    private static final char d = "0".charAt(0);
    private static final char e = "9".charAt(0);
    private static final char f = "`".charAt(0);
    private static final char g = "~".charAt(0);
    private static k b = null;
    public static k a = null;
    private byte[] a;
    private Image[][] a;
    private int c = "`0~";
    private int[] a;
    private Image a;
    private int[] b;
    private static Vector a;
    private static int[] c;
    private static int[] d;
    private int d = -2;
    public int a = 1;
    public int b = 5;
    private static int e;
    private int f = 0;
    private int g;
    private int h = 0;

    public a(String string, String object, String string2, int[] nArray) {
        int n2;
        int n3;
        String string3;
        Closeable closeable;
        Object var22_15;
        InputStream inputStream;
        Class<?> clazz;
        String string4;
        if (b == null) {
            b = be.a("menu/digits.png", 8, 11);
        }
        try {
            this.a = Image.createImage((String)string);
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "font img: " + exception;
            return;
        }
        try {
            int n4;
            string4 = object;
            clazz = this.getClass();
            inputStream = null;
            var22_15 = null;
            inputStream = bi._m(clazz, string4);
            object = inputStream;
            ((InputStream)object).read();
            ((InputStream)object).read();
            ((InputStream)object).read();
            closeable = new ByteArrayOutputStream();
            byte[] byArray = new byte[128];
            while ((n4 = ((InputStream)object).read(byArray)) > 2) {
                ((ByteArrayOutputStream)closeable).write(byArray, 0, n4 - 2);
            }
            string3 = new String(((ByteArrayOutputStream)closeable).toByteArray(), "UTF-8");
            ((InputStream)object).close();
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "font chars: " + exception;
            return;
        }
        int n5 = string3.length();
        this.a = new byte[n5];
        try {
            string4 = string2;
            clazz = this.getClass();
            inputStream = null;
            var22_15 = null;
            inputStream = bi._m(clazz, string4);
            closeable = inputStream;
            ((InputStream)closeable).read(this.a);
            ((InputStream)closeable).close();
        }
        catch (Exception exception) {
            String cfr_ignored_2 = "font widths: " + exception;
            return;
        }
        this.a = new int[256];
        for (n3 = 0; n3 < this.a.length; ++n3) {
            this.a[n3] = -1;
        }
        for (n3 = 0; n3 < n5; ++n3) {
            int n6 = a.a(string3.charAt(n3));
            if (n6 > 255) {
                String cfr_ignored_3 = "" + n6 + ": " + string3.charAt(n3) + " " + string3.charAt(n3);
                continue;
            }
            this.a[n6] = n3;
        }
        this.c = this.a.getHeight();
        if (nArray == null) {
            this.b = new int[this.a.length];
            this.b[0] = 0;
            for (n3 = 1; n3 < this.a.length; ++n3) {
                this.b[n3] = this.b[n3 - 1] + this.a[n3 - 1];
            }
            return;
        }
        this.g = nArray.length;
        this.a = new Image[this.g][n5];
        int n7 = 0;
        int n8 = this.a.getWidth();
        int[] nArray2 = new int[n8 * this.c];
        this.a.getRGB(nArray2, 0, n8, 0, 0, n8, this.c);
        int[][] nArray3 = new int[n8][this.c];
        for (n2 = 0; n2 < this.c; ++n2) {
            for (n3 = 0; n3 < n8; ++n3) {
                nArray3[n3][n2] = nArray2[n7];
                ++n7;
            }
        }
        this.a = null;
        System.gc();
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        for (int i2 = 0; i2 < this.g; ++i2) {
            n7 = 0;
            for (int i3 = 0; i3 < n5; ++i3) {
                int[] nArray4 = new int[this.a[i3] * this.c];
                n8 = 0;
                for (n2 = 0; n2 < this.c; ++n2) {
                    for (n3 = 0; n3 < this.a[i3]; ++n3) {
                        if (nArray[i2] == -1) {
                            nArray4[n8] = nArray3[n7 + n3][n2];
                        } else {
                            int n9 = nArray3[n7 + n3][n2];
                            int n10 = (0xFF000000 & n9) >> 24;
                            int n11 = (0xFF0000 & n9) >> 16;
                            int n12 = (0xFF00 & n9) >> 8;
                            n9 = 0xFF & n9;
                            int n13 = nArray[i2];
                            int n14 = (0xFF000000 & n13) >> 24;
                            int n15 = (0xFF0000 & n13) >> 16;
                            int n16 = (0xFF00 & n13) >> 8;
                            n13 = 0xFF & n13;
                            if (n10 < 0) {
                                n10 += 256;
                            }
                            if (n14 < 0) {
                                n14 += 256;
                            }
                            n10 = n10 * n14 / 255;
                            n11 = (n11 * (255 - n11) + n15 * n11) / 255;
                            n12 = (n12 * (255 - n12) + n16 * n12) / 255;
                            n9 = (n9 * (255 - n9) + n13 * n9) / 255;
                            nArray4[n8] = n9 + (n12 << 8) + (n11 << 16) + (n10 << 24);
                        }
                        ++n8;
                    }
                }
                this.a[i2][i3] = Image.createRGBImage((int[])nArray4, (int)this.a[i3], (int)this.c, (boolean)true);
                n7 += this.a[i3];
            }
        }
    }

    public static void a() {
        a = new Vector();
        try {
            int n2 = 0;
            while (true) {
                Image image = Image.createImage((String)("/font/icons/ico" + n2 + ".png"));
                a.addElement(image);
                ++n2;
            }
        }
        catch (Exception exception) {
            if (a.size() > 0) {
                c = new int[a.size()];
                d = new int[a.size()];
                for (int i2 = 0; i2 < a.size(); ++i2) {
                    Image image = (Image)a.elementAt(i2);
                    a.c[i2] = image.getWidth();
                    a.d[i2] = image.getHeight();
                }
            }
            return;
        }
    }

    public final int a() {
        return this.c;
    }

    private static int a(char c2) {
        if (c2 >= '\u0401') {
            return c2 + 128 - 1025;
        }
        return c2;
    }

    private int b(char c2) {
        int n2 = a.a(c2);
        c2 = (char)n2;
        if (n2 < 0 || c2 > '\u00ff') {
            return -1;
        }
        return this.a[c2];
    }

    public final int a(String string) {
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            int n3 = this.b(string.charAt(i2));
            if (n3 == -1) continue;
            n2 += this.a[n3] + this.d;
        }
        return n2;
    }

    private boolean a(Graphics object, String string, int n2, int n3, int n4, int n5, boolean n6) {
        a a2 = this;
        if (n3 + a2.c < 0 || n3 > be.d) {
            return false;
        }
        if (n5 == 1) {
            n2 -= n4;
        } else if (n5 == 2) {
            n2 -= n4 / 2;
        }
        if (n6 == 0) {
            n4 = n3;
            n3 = n2;
            String string2 = string;
            string = object;
            object = this;
            boolean bl2 = false;
            boolean bl3 = false;
            String string3 = "";
            for (n5 = 0; n5 < string2.length(); ++n5) {
                char c2 = string2.charAt(n5);
                if (bl2) {
                    if (c2 >= d && c2 <= e) {
                        string3 = string3 + c2;
                        if (n5 < string2.length() - 1) continue;
                    }
                    n6 = Integer.parseInt(string3);
                    if (bl3) {
                        if (n6 < a.size()) {
                            string.drawImage((Image)a.elementAt(n6), n3, n4 - (d[n6] - ((a)object).c) / 2 - 1, 0);
                            n3 += c[n6] + ((a)object).d;
                        }
                    } else if (n6 < ((a)object).g) {
                        ((a)object).f = n6;
                    }
                    bl2 = false;
                    if (n5 >= string2.length() - 1 || c2 == g) continue;
                    --n5;
                    continue;
                }
                if (c2 == a || c2 == f) {
                    bl3 = c2 == a;
                    bl2 = true;
                    string3 = "";
                    continue;
                }
                if (c2 == b) {
                    n3 += ((a)object).b;
                    continue;
                }
                if (c2 == g || (n6 = super.b(c2)) == -1) continue;
                string.drawImage(((a)object).a[((a)object).f][n6], n3, n4, 0);
                n3 += ((a)object).a[n6] + ((a)object).d;
            }
        }
        return true;
    }

    public final int a(Graphics graphics, String string, int n2, int n3, int n4, int n5) {
        return this.a(graphics, string, n2, n3, n4, n5, false);
    }

    /*
     * Unable to fully structure code
     */
    private int a(Graphics var1_1, String var2_2, int var3_3, int var4_4, int var5_5, int var6_6, boolean var7_7) {
        this.f = 0;
        var11_8 = "";
        var12_9 = "";
        var13_10 = 0;
        var14_11 = 0;
        var15_12 = this.c;
        var16_13 = false;
        var17_14 = false;
        var18_15 = false;
        var19_16 = false;
        var20_17 = "";
        for (var8_18 = 0; var8_18 < var2_2.length(); ++var8_18) {
            block33: {
                var10_26 = var2_2.charAt(var8_18);
                if (var17_14) {
                    if (var10_26 >= a.d && var10_26 <= a.e) {
                        var20_17 = var20_17 + (char)var10_26;
                        if (var8_18 < var2_2.length() - 1) continue;
                    }
                    var9_19 = Integer.parseInt(var20_17);
                    if (var18_15) {
                        if (var9_19 < a.a.size()) {
                            if (var13_10 > 0) {
                                var13_10 += this.d;
                            }
                            var13_10 += a.c[var9_19];
                            var11_8 = var11_8 + a.a + var20_17 + a.g;
                        }
                    } else {
                        var11_8 = var11_8 + a.f + var20_17 + a.g;
                    }
                    var17_14 = false;
                    if (var8_18 >= var2_2.length() - 1 || var10_26 == a.g) continue;
                    --var8_18;
                    continue;
                }
                if (var10_26 != a.b) break block33;
                if (var13_10 == 0) {
                    var12_9 = var12_9 + (char)var10_26;
                    if (var14_11 > 0) {
                        var14_11 += this.d;
                    }
                    var14_11 += this.b;
                    var16_13 = false;
                    continue;
                }
                if (var14_11 <= 0) ** GOTO lbl54
                var10_26 = var14_11 + var13_10 + this.d;
                if (var16_13) {
                    var10_26 += this.b + this.d;
                    var9_20 = var12_9 + " " + var11_8;
                } else {
                    var9_20 = var12_9 + var11_8;
                }
                if (var5_5 < 0 || var10_26 <= var5_5) {
                    var12_9 = var9_20;
                    var14_11 = var10_26;
                } else {
                    var9_21 = this.a(var1_1, var12_9, var3_3, var4_4, var14_11, var6_6, var7_7);
                    var19_16 = var19_16 != false || var9_21 != false;
                    var4_4 += this.c + this.a;
                    var15_12 += this.c + this.a;
lbl54:
                    // 2 sources

                    var12_9 = var11_8;
                    var14_11 = var13_10;
                }
                var16_13 = true;
                var11_8 = "";
                var13_10 = 0;
                continue;
            }
            if (var10_26 == a.c) {
                if (var13_10 == 0) {
                    var9_19 = (int)this.a(var1_1, var12_9, var3_3, var4_4, var14_11, var6_6, var7_7);
                    var19_16 = var19_16 != false || var9_19 != 0;
                } else if (var14_11 > 0) {
                    var10_26 = var14_11 + var13_10 + this.d;
                    if (var16_13) {
                        var10_26 += this.b + this.d;
                        var9_22 = var12_9 + " " + var11_8;
                    } else {
                        var9_22 = var12_9 + var11_8;
                    }
                    if (var5_5 >= 0 && var10_26 > var5_5) {
                        var9_19 = (int)this.a(var1_1, var12_9, var3_3, var4_4, var14_11, var6_6, var7_7);
                        var19_16 = var19_16 != false || var9_19 != 0;
                        var15_12 += this.c + this.a;
                        var9_19 = (int)this.a(var1_1, var11_8, var3_3, var4_4 += this.c + this.a, var13_10, var6_6, var7_7);
                        var19_16 = var19_16 != false || var9_19 != 0;
                    } else {
                        var9_19 = (int)this.a(var1_1, var9_22, var3_3, var4_4, var10_26, var6_6, var7_7);
                        var19_16 = var19_16 != false || var9_19 != 0;
                    }
                } else {
                    var9_19 = (int)this.a(var1_1, var11_8, var3_3, var4_4, var13_10, var6_6, var7_7);
                    var19_16 = var19_16 != false || var9_19 != 0;
                }
                var4_4 += this.c + this.a;
                var15_12 += this.c + this.a;
                var12_9 = "";
                var14_11 = 0;
                var11_8 = "";
                var13_10 = 0;
                var16_13 = false;
                continue;
            }
            if (var10_26 == a.a || var10_26 == a.f) {
                var18_15 = var10_26 == a.a;
                var17_14 = true;
                var20_17 = "";
                continue;
            }
            if (var10_26 == a.g || (var9_19 = this.b((char)var10_26)) == -1) continue;
            var11_8 = var11_8 + (char)var10_26;
            if (var13_10 > 0) {
                var13_10 += this.d;
            }
            var13_10 += this.a[var9_19];
        }
        if (var13_10 == 0) {
            var9_19 = (int)this.a(var1_1, var12_9, var3_3, var4_4, var14_11, var6_6, var7_7);
            var19_16 = var19_16 != false || var9_19 != 0;
        } else if (var14_11 > 0) {
            var10_26 = var14_11 + var13_10 + this.d;
            if (var16_13) {
                var10_26 += this.b + this.d;
                var9_23 = var12_9 + " " + var11_8;
            } else {
                var9_23 = var12_9 + var11_8;
            }
            if (var5_5 >= 0 && var10_26 > var5_5) {
                var9_24 = this.a(var1_1, var12_9, var3_3, var4_4, var14_11, var6_6, var7_7);
                var19_16 = var19_16 != false || var9_24 != false;
                var15_12 += this.c + this.a;
                var9_24 = this.a(var1_1, var11_8, var3_3, var4_4 += this.c + this.a, var13_10, var6_6, var7_7);
                var19_16 = var19_16 != false || var9_24 != false;
            } else {
                var9_25 = this.a(var1_1, var9_23, var3_3, var4_4, var10_26, var6_6, var7_7);
                var19_16 = var19_16 != false || var9_25 != false;
            }
        } else {
            var9_19 = (int)this.a(var1_1, var11_8, var3_3, var4_4, var13_10, var6_6, var7_7);
            v0 = var19_16 = var19_16 != false || var9_19 != 0;
        }
        if (var19_16 || var7_7) {
            return var15_12;
        }
        return -1;
    }

    public final int a(String string, int n2) {
        return this.a(null, string, 0, 0, n2, 0, true);
    }

    private static int b(Graphics graphics, String string, int n2, int n3, int n4, int n5, boolean bl2) {
        Font font = be.a;
        n5 = n5 == 2 ? 17 : (n5 == 1 ? 24 : 0);
        String string2 = "";
        String string3 = "";
        int n6 = font.getHeight();
        int n7 = 0;
        int n8 = 0;
        for (int i2 = 0; i2 <= string.length(); ++i2) {
            char c2 = i2 == string.length() ? c : string.charAt(i2);
            if (c2 == b || c2 == c) {
                String string4;
                int n9 = n8 + n7;
                if (n8 != 0 && n7 != 0) {
                    n9 += font.charWidth(b);
                    string4 = string2 + " " + string3;
                } else {
                    string4 = string2 + string3;
                }
                if (n9 > n4 && n4 > 0) {
                    if (!bl2) {
                        graphics.drawString(string2, n2, n3, n5);
                    }
                    n3 += font.getHeight() + e;
                    n6 += font.getHeight() + e;
                    string2 = string3;
                    n7 = n8;
                } else {
                    string2 = string4;
                    n7 = n9;
                }
                if (c2 == c) {
                    if (!bl2) {
                        graphics.drawString(string2, n2, n3, n5);
                    }
                    if (i2 != string.length()) {
                        n3 += font.getHeight() + e;
                        n6 += font.getHeight() + e;
                    }
                    string2 = "";
                    n7 = 0;
                }
                string3 = "";
                n8 = 0;
                continue;
            }
            string3 = string3 + c2;
            n8 += font.charWidth(c2);
        }
        return n6;
    }

    public static void a(Graphics graphics, String string, int n2, int n3, int n4, int n5) {
        a.b(graphics, string, n2, n3, n4, n5, false);
    }

    public static int b(String string, int n2) {
        return a.b(null, string, 0, 0, n2, 0, true);
    }

    public static int b(String string) {
        return be.a.stringWidth(string);
    }

    public static void a(Graphics graphics, String string, int n2, int n3, int n4) {
        n2 -= string.length() * a.b.c - (string.length() - 1 << 1);
        for (n4 = 0; n4 < string.length(); ++n4) {
            char c2 = string.charAt(n4);
            int n5 = -1;
            if (c2 >= '0' && c2 <= '9') {
                n5 = c2 - 48;
            } else if (c2 == '+') {
                n5 = 10;
            } else if (c2 == '-') {
                n5 = 11;
            } else if (c2 == '/') {
                n5 = 12;
            }
            if (n5 == -1) continue;
            a.b.a = n5;
            b.a(n2, n3);
            b.a(graphics);
            k k2 = b;
            n5 = k2.c;
            n2 += n5 - 2;
        }
    }

    public static void b(Graphics graphics, String string, int n2, int n3, int n4) {
        boolean bl2 = false;
        String string2 = "";
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            n4 = c2;
            if (c2 == a) {
                bl2 = true;
                continue;
            }
            if (n4 == g) {
                bl2 = false;
                Image image = (Image)a.elementAt(Integer.parseInt(string2));
                graphics.drawImage(image, n2, n3 -= image.getHeight() >> 1, 0);
                n2 += image.getWidth();
                n3 += a.a.d >> 1;
                continue;
            }
            if (!bl2) {
                a.a.a = n4 == d ? 9 : n4 - 49;
                a.a(n2, n3);
                a.a(graphics);
                n2 += a.a.c - 4;
                continue;
            }
            string2 = string2 + (char)n4;
        }
    }

    static {
        e = -1;
    }
}

