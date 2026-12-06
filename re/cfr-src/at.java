/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class at {
    public static byte[][] a = new byte[][]{{0, -13, 0, 1}, {0, -19, 0, 1}, {0, -9, 0, 1}, {0, -10, 0, 1}, {0, -12, 0, 1}, {0, -2, 0, 1}, {0, -10, 0, 1}, {0, -2, 0, 1}, {0, -2, 0, 1}, {0, 0, 0, 1}, {0, -2, 0, 1}, {0, 0, 0, 0}, {0, -6, 0, 1}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
    private byte a;
    private k a;
    private byte b;
    private byte c;
    private boolean a;

    public at(byte by, k k2, byte[] byArray) {
        this.a = by;
        this.a = k2;
        switch (this.a) {
            case 0: {
                this.b = byArray[0];
                this.c = byArray[1];
                this.a = byArray[2] == 1;
            }
        }
    }

    public final void a(Graphics object, az az2) {
        switch (this.a) {
            case 0: {
                Graphics graphics = object;
                az az3 = az2;
                object = az3;
                object = az2;
                i i2 = az2.a;
                int n2 = object.g / 10 - bi.k - az2.l;
                int n3 = ((ax)az3).f / 10 - bi.j;
                az2 = graphics;
                object = this;
                byte by = i2.b;
                byte by2 = object.b;
                byte by3 = object.c;
                if (!object.a) {
                    if (i2.a == az.b[0]) {
                        by = az.a[0];
                        if (i2.b - 12 == 2) {
                            by2 = (byte)(by2 - 1);
                        }
                        if (i2.b - 12 == 3) {
                            by2 = (byte)(by2 - 1);
                        }
                    } else if (i2.a == az.c[0]) {
                        by = az.a[1];
                        if (i2.b - 17 == 2) {
                            by3 = (byte)(by3 - 1);
                        }
                        if (i2.b - 17 == 3) {
                            by3 = (byte)(by3 - 1);
                        }
                        by2 = (byte)(by2 + 2);
                    } else if (i2.a == az.d[0]) {
                        by = az.a[2];
                        if (i2.b - 22 == 2) {
                            by2 = (byte)(by2 - 1);
                        }
                        if (i2.b - 22 == 3) {
                            by2 = (byte)(by2 - 1);
                        }
                        by3 = (byte)(by3 + 2);
                    } else if (i2.a == az.e[0]) {
                        by = az.a[3];
                        if (i2.b - 27 == 0) {
                            by3 = (byte)(by3 - 1);
                        }
                        if (i2.b - 27 == 1) {
                            by3 = (byte)(by3 - 1);
                        }
                        by2 = (byte)(by2 - 2);
                    }
                }
                object.a.a = by;
                object.a.a(n3 - object.a.c / 2 + by2, n2 - object.a.d / 2 + by3);
                object.a.a((Graphics)az2);
                return;
            }
            case 1: {
                Graphics graphics = object;
                az az4 = az2;
                object = az4;
                object = az2;
                i i3 = az2.a;
                int n4 = object.g / 10 - bi.k - az2.l;
                int n5 = ((ax)az4).f / 10 - bi.j;
                az2 = graphics;
                object = this;
                byte by = i3.b;
                object.a.a = by;
                object.a.a(n5 - object.a.c / 2, n4 - object.a.d / 2);
                object.a.a((Graphics)az2);
            }
        }
    }
}

