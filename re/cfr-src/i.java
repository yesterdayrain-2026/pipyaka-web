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
public final class i {
    public k a;
    public int a;
    public int b;
    public boolean a;
    private long a;
    public byte[] a;
    private byte d;
    public byte a;
    public byte b;
    private boolean b;
    private boolean c;
    private byte e;
    private byte f;
    private byte g;
    public short a;
    public byte c;

    public i(k k2) {
        this.a = k2;
        this.a = this.a.c;
        this.b = this.a.d;
        this.c = (byte)-1;
    }

    public final void a(byte[] byArray, byte by, byte by2, byte by3, byte by4, boolean bl2, boolean bl3, byte by5) {
        if (!this.a) {
            this.b = bl2;
            this.c = bl3;
            this.a = by5;
            if (byArray != null) {
                this.a = byArray;
                this.a = !this.c ? (byte)0 : (byte)(this.a.length - 1);
                this.d = (byte)this.a.length;
                this.b = this.a[this.a];
            } else {
                this.a = null;
                this.e = by;
                this.f = by2;
                this.g = by3;
                this.d = by4;
                this.b = this.e;
                this.a = 0;
            }
            this.a = bi.a;
            this.a = true;
        }
    }

    public final void a(byte[] byArray, boolean bl2, boolean bl3, byte by) {
        this.a(byArray, (byte)0, (byte)0, (byte)0, (byte)0, bl2, bl3, by);
    }

    public final void a(boolean bl2, boolean bl3, byte by) {
        this.a(null, bl3 ? (byte)(this.a.g - 1) : (byte)0, (byte)-1, (byte)-1, (byte)this.a.g, bl2, bl3, by);
    }

    public final void a(byte by, byte by2) {
        if (by == this.b) {
            return;
        }
        this.a = false;
        boolean bl2 = by - this.b < 0;
        this.a(null, this.b, bl2 ? by : (byte)-1, (byte)-1, !bl2 ? (byte)(by + 1) : (byte)this.a.g, false, bl2, by2);
    }

    public final void a() {
        this.a = false;
        this.a = null;
        this.c = (byte)-1;
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.a.a = this.b;
        this.a.a(n2 - this.a / 2, n3 - this.b / 2);
        this.a.a(graphics);
    }

    public final void b() {
        if (this.a == -1) {
            return;
        }
        if (this.a && bi.a - this.a >= (long)this.a) {
            this.a = bi.a;
            if (this.a != null) {
                if (this.a >= this.a.length || this.a < 0) {
                    if (this.b && this.c >= 0) {
                        this.c = (byte)(this.c - 1);
                        if (this.c == 0 || this.c == -1) {
                            this.b = false;
                        }
                    }
                    if (this.b) {
                        this.a = this.a < 0 ? (byte)(this.a.length - 1) : (byte)0;
                    } else {
                        this.a();
                        return;
                    }
                }
                this.b = this.a[this.a];
                if (this.c) {
                    this.a = (byte)(this.a - 1);
                    return;
                }
                this.a = (byte)(this.a + 1);
                return;
            }
            this.b = this.c ? (byte)(this.b - 1) : (byte)(this.b + 1);
            if (this.g != -1) {
                if (this.b > this.g) {
                    this.b = this.f;
                } else if (this.b < this.f) {
                    this.b = this.g;
                }
                this.a = (byte)(this.a + 1);
                if (this.a >= this.d) {
                    if (this.b && this.c >= 0) {
                        this.c = (byte)(this.c - 1);
                        if (this.c == 0 || this.c == -1) {
                            this.b = false;
                        }
                    }
                    if (this.b) {
                        this.b = this.e;
                        this.a = 0;
                        return;
                    }
                    this.a = 0;
                    this.a();
                    return;
                }
            } else {
                if (this.b >= this.d) {
                    if (this.b && this.c >= 0) {
                        this.c = (byte)(this.c - 1);
                        if (this.c == 0 || this.c == -1) {
                            this.b = false;
                        }
                    }
                    if (this.b) {
                        if (this.f != -1) {
                            this.b = this.f;
                            return;
                        }
                        this.b = this.e;
                        return;
                    }
                    this.b = (byte)(this.b - 1);
                    this.a();
                    return;
                }
                if (this.b < (this.f != -1 ? this.f : (byte)0)) {
                    if (this.b && this.c >= 0) {
                        this.c = (byte)(this.c - 1);
                        if (this.c == 0 || this.c == -1) {
                            this.b = false;
                        }
                    }
                    if (this.b) {
                        this.b = (byte)(this.d - 1);
                        return;
                    }
                    this.b = (byte)(this.b + 1);
                    this.a();
                }
            }
        }
    }
}

