package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:a.class */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f5a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Image[][] f6a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int f7c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int[] f8a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Image f9a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int[] f10b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Vector f11a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int[] f12c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[] f13d;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private int f19g;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static final char f0b = " ".charAt(0);

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static final char f1c = "\n".charAt(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final char f2a = "^".charAt(0);
    private static final char d = "0".charAt(0);
    private static final char e = "9".charAt(0);
    private static final char f = "`".charAt(0);
    private static final char g = "~".charAt(0);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static k f3b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static k f4a = null;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static int f17e = -1;
    public String a = "`0~";
    public String b = "`0~";
    public String c = "`0~";

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int f14d = -2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f15a = 1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f16b = 5;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private int f18f = 0;
    private int h = 0;

    public a(String str, String str2, String str3, int[] iArr) {
        if (f3b == null) {
            f3b = be.a("menu/digits.png", 8, 11);
        }
        try {
            this.f9a = Image.createImage(str);
            try {
                InputStream inputStream_m = bi._m(getClass(), str2);
                inputStream_m.read();
                inputStream_m.read();
                inputStream_m.read();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[128];
                while (true) {
                    int i = inputStream_m.read(bArr);
                    if (i <= 2) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i - 2);
                    }
                }
                String str4 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                inputStream_m.close();
                int length = str4.length();
                this.f5a = new byte[length];
                try {
                    InputStream inputStream_m2 = bi._m(getClass(), str3);
                    inputStream_m2.read(this.f5a);
                    inputStream_m2.close();
                    this.f8a = new int[256];
                    for (int i2 = 0; i2 < this.f8a.length; i2++) {
                        this.f8a[i2] = -1;
                    }
                    for (int i3 = 0; i3 < length; i3++) {
                        int iA = a(str4.charAt(i3));
                        if (iA > 255) {
                            new StringBuffer().append("").append(iA).append(": ").append(str4.charAt(i3)).append(" ").append((int) str4.charAt(i3)).toString();
                        } else {
                            this.f8a[iA] = i3;
                        }
                    }
                    this.f7c = this.f9a.getHeight();
                    if (iArr == null) {
                        this.f10b = new int[this.f5a.length];
                        this.f10b[0] = 0;
                        for (int i4 = 1; i4 < this.f5a.length; i4++) {
                            this.f10b[i4] = this.f10b[i4 - 1] + this.f5a[i4 - 1];
                        }
                        return;
                    }
                    this.f19g = iArr.length;
                    this.f6a = new Image[this.f19g][length];
                    int i5 = 0;
                    int width = this.f9a.getWidth();
                    int[] iArr2 = new int[width * this.f7c];
                    this.f9a.getRGB(iArr2, 0, width, 0, 0, width, this.f7c);
                    int[][] iArr3 = new int[width][this.f7c];
                    for (int i6 = 0; i6 < this.f7c; i6++) {
                        for (int i7 = 0; i7 < width; i7++) {
                            iArr3[i7][i6] = iArr2[i5];
                            i5++;
                        }
                    }
                    this.f9a = null;
                    System.gc();
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused) {
                    }
                    for (int i8 = 0; i8 < this.f19g; i8++) {
                        int i9 = 0;
                        for (int i10 = 0; i10 < length; i10++) {
                            int[] iArr4 = new int[this.f5a[i10] * this.f7c];
                            int i11 = 0;
                            for (int i12 = 0; i12 < this.f7c; i12++) {
                                for (int i13 = 0; i13 < this.f5a[i10]; i13++) {
                                    if (iArr[i8] == -1) {
                                        iArr4[i11] = iArr3[i9 + i13][i12];
                                    } else {
                                        int i14 = iArr3[i9 + i13][i12];
                                        int i15 = ((-16777216) & i14) >> 24;
                                        int i16 = (16711680 & i14) >> 16;
                                        int i17 = (65280 & i14) >> 8;
                                        int i18 = 255 & i14;
                                        int i19 = iArr[i8];
                                        int i20 = ((-16777216) & i19) >> 24;
                                        int i21 = (16711680 & i19) >> 16;
                                        int i22 = (65280 & i19) >> 8;
                                        int i23 = 255 & i19;
                                        iArr4[i11] = (((i18 * (255 - i18)) + (i23 * i18)) / 255) + ((((i17 * (255 - i17)) + (i22 * i17)) / 255) << 8) + ((((i16 * (255 - i16)) + (i21 * i16)) / 255) << 16) + ((((i15 < 0 ? i15 + 256 : i15) * (i20 < 0 ? i20 + 256 : i20)) / 255) << 24);
                                    }
                                    i11++;
                                }
                            }
                            this.f6a[i8][i10] = Image.createRGBImage(iArr4, this.f5a[i10], this.f7c, true);
                            i9 += this.f5a[i10];
                        }
                    }
                } catch (Exception e2) {
                    new StringBuffer().append("font widths: ").append(e2).toString();
                }
            } catch (Exception e3) {
                new StringBuffer().append("font chars: ").append(e3).toString();
            }
        } catch (Exception e4) {
            new StringBuffer().append("font img: ").append(e4).toString();
        }
    }

    public static void a() {
        f11a = new Vector();
        int i = 0;
        while (true) {
            try {
                f11a.addElement(Image.createImage(new StringBuffer().append("/font/icons/ico").append(i).append(".png").toString()));
                i++;
            } catch (Exception unused) {
                if (f11a.size() > 0) {
                    f12c = new int[f11a.size()];
                    f13d = new int[f11a.size()];
                    for (int i2 = 0; i2 < f11a.size(); i2++) {
                        Image image = (Image) f11a.elementAt(i2);
                        f12c[i2] = image.getWidth();
                        f13d[i2] = image.getHeight();
                    }
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int m1a() {
        return this.f7c;
    }

    private static int a(char c) {
        return c >= 1025 ? (c + 128) - 1025 : c;
    }

    private int b(char c) {
        int iA = a(c);
        if (iA < 0 || iA > 255) {
            return -1;
        }
        return this.f8a[iA];
    }

    public final int a(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            int iB = b(str.charAt(i2));
            if (iB != -1) {
                i += this.f5a[iB] + this.f14d;
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0098 A[PHI: r18
  0x0098: PHI (r18v4 java.lang.String) = (r18v1 java.lang.String), (r18v1 java.lang.String), (r18v5 java.lang.String) binds: [B:22:0x006c, B:24:0x0074, B:26:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ef  */
    private boolean a(Graphics graphics, String str, int i, int i2, int i3, int i4, boolean z) {
        int iB;
        int i5;
        if (i2 + this.f7c < 0 || i2 > be.f273d) {
            return false;
        }
        if (i4 == 1) {
            i -= i3;
        } else if (i4 == 2) {
            i -= i3 / 2;
        }
        if (z) {
            return true;
        }
        int i6 = i;
        boolean z2 = false;
        boolean z3 = false;
        String string = "";
        int i7 = 0;
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            if (z2) {
                if (cCharAt < d || cCharAt > e) {
                    i5 = Integer.parseInt(string);
                    if (z3) {
                        if (i5 < f11a.size()) {
                            graphics.drawImage((Image) f11a.elementAt(i5), i6, (i2 - ((f13d[i5] - this.f7c) / 2)) - 1, 0);
                            i6 += f12c[i5] + this.f14d;
                        }
                    } else if (i5 < this.f19g) {
                        this.f18f = i5;
                    }
                    z2 = false;
                    if (i7 >= str.length() - 1 && cCharAt != g) {
                        i7--;
                    }
                } else {
                    string = new StringBuffer().append(string).append(cCharAt).toString();
                    if (i7 >= str.length() - 1) {
                        i5 = Integer.parseInt(string);
                        if (z3) {
                            if (i5 < f11a.size()) {
                                graphics.drawImage((Image) f11a.elementAt(i5), i6, (i2 - ((f13d[i5] - this.f7c) / 2)) - 1, 0);
                                i6 += f12c[i5] + this.f14d;
                            }
                        } else if (i5 < this.f19g) {
                            this.f18f = i5;
                        }
                        z2 = false;
                        if (i7 >= str.length() - 1) {
                        }
                    }
                }
            } else if (cCharAt == f2a || cCharAt == f) {
                z3 = cCharAt == f2a;
                z2 = true;
                string = "";
            } else if (cCharAt == f0b) {
                i6 += this.f16b;
            } else if (cCharAt != g && (iB = b(cCharAt)) != -1) {
                graphics.drawImage(this.f6a[this.f18f][iB], i6, i2, 0);
                i6 += this.f5a[iB] + this.f14d;
            }
            i7++;
        }
        return true;
    }

    public final int a(Graphics graphics, String str, int i, int i2, int i3, int i4) {
        return m2a(graphics, str, i, i2, i3, i4, false);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13451. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private int m2a(javax.microedition.lcdui.Graphics r10, java.lang.String r11, int r12, int r13, int r14, int r15, boolean r16) {
        /*
            Method dump skipped, instruction units count: 1345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a.m2a(javax.microedition.lcdui.Graphics, java.lang.String, int, int, int, int, boolean):int");
    }

    public final int a(String str, int i) {
        return m2a((Graphics) null, str, 0, 0, i, 0, true);
    }

    private static int b(Graphics graphics, String str, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        String string;
        int iCharWidth;
        Font font = be.f274a;
        if (i4 == 2) {
            i5 = 17;
        } else {
            i5 = i4 == 1 ? 24 : 0;
        }
        int i6 = i5;
        String str2 = "";
        String string2 = "";
        int height = font.getHeight();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i9 <= str.length()) {
            char cCharAt = i9 == str.length() ? f1c : str.charAt(i9);
            if (cCharAt == f0b || cCharAt == f1c) {
                int iCharWidth2 = i8 + i7;
                if (i8 == 0 || i7 == 0) {
                    string = new StringBuffer().append(str2).append(string2).toString();
                } else {
                    iCharWidth2 += font.charWidth(f0b);
                    string = new StringBuffer().append(str2).append(" ").append(string2).toString();
                }
                if (iCharWidth2 <= i3 || i3 <= 0) {
                    str2 = string;
                    i7 = iCharWidth2;
                } else {
                    if (!z) {
                        graphics.drawString(str2, i, i2, i6);
                    }
                    i2 += font.getHeight() + f17e;
                    height += font.getHeight() + f17e;
                    str2 = string2;
                    i7 = i8;
                }
                if (cCharAt == f1c) {
                    if (!z) {
                        graphics.drawString(str2, i, i2, i6);
                    }
                    if (i9 != str.length()) {
                        i2 += font.getHeight() + f17e;
                        height += font.getHeight() + f17e;
                    }
                    str2 = "";
                    i7 = 0;
                }
                string2 = "";
                iCharWidth = 0;
            } else {
                string2 = new StringBuffer().append(string2).append(cCharAt).toString();
                iCharWidth = i8 + font.charWidth(cCharAt);
            }
            i8 = iCharWidth;
            i9++;
        }
        return height;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m3a(Graphics graphics, String str, int i, int i2, int i3, int i4) {
        b(graphics, str, i, i2, i3, i4, false);
    }

    public static int b(String str, int i) {
        return b(null, str, 0, 0, i, 0, true);
    }

    public static int b(String str) {
        return be.f274a.stringWidth(str);
    }

    public static void a(Graphics graphics, String str, int i, int i2, int i3) {
        int length = i - ((str.length() * f3b.c) - ((str.length() - 1) << 1));
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            int i5 = -1;
            if (cCharAt >= '0' && cCharAt <= '9') {
                i5 = cCharAt - '0';
            } else if (cCharAt == '+') {
                i5 = 10;
            } else if (cCharAt == '-') {
                i5 = 11;
            } else if (cCharAt == '/') {
                i5 = 12;
            }
            if (i5 != -1) {
                f3b.a = i5;
                f3b.a(length, i2);
                f3b.a(graphics);
                length += f3b.c - 2;
            }
        }
    }

    public static void b(Graphics graphics, String str, int i, int i2, int i3) {
        boolean z = false;
        String string = "";
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == f2a) {
                z = true;
            } else if (cCharAt == g) {
                z = false;
                Image image = (Image) f11a.elementAt(Integer.parseInt(string));
                int height = i2 - (image.getHeight() >> 1);
                graphics.drawImage(image, i, height, 0);
                i += image.getWidth();
                i2 = height + (f4a.d >> 1);
            } else if (z) {
                string = new StringBuffer().append(string).append(cCharAt).toString();
            } else {
                if (cCharAt == d) {
                    f4a.a = 9;
                } else {
                    f4a.a = cCharAt - '1';
                }
                f4a.a(i, i2);
                f4a.a(graphics);
                i += f4a.c - 4;
            }
        }
    }
}
