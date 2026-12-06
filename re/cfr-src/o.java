/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class o {
    public boolean a;
    public byte a;
    public byte b;
    private az[] a;
    private long a;
    private byte e;
    public boolean b;
    private byte f;
    private byte g;
    private byte h;
    private byte i;
    private byte j;
    public byte c;
    private byte k;
    public byte d = 0;
    public i a;
    public int a = null;
    public int b;

    public o(byte by, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7, byte by8, boolean bl2, byte by9) {
        this.a = by;
        this.b = by2;
        this.f = by3;
        this.e = this.g = by4;
        this.h = by5;
        this.i = by6;
        this.j = by7;
        this.c = by8;
        if (this.c == 0) {
            this.b = true;
        } else {
            this.c = this.c == 1 ? (byte)-1 : (byte)(this.c - 2);
        }
        if (this.h > 0) {
            this.a = new az[this.h];
        }
        if (this.c != 0 && this.f != 2) {
            this.d = this.g;
        }
        this.a = !bl2;
        this.k = by9;
        this.a = 0L;
        bi.k.addElement(this);
    }

    public final void a() {
        if (this.a && this.a != null) {
            this.a.b();
        }
        if (!this.a || this.e == 0) {
            return;
        }
        if (this.a > 0L) {
            --this.a;
        }
        if (bi.a % 10L != 0L) {
            return;
        }
        boolean bl2 = true;
        if (this.a != null) {
            bl2 = false;
            for (int n2 = 0; n2 < this.a.length; n2 = (int)((byte)(n2 + 1))) {
                if (this.a[n2] != null && this.a[n2].b) {
                    this.a[n2] = null;
                }
                if (this.a[n2] != null) continue;
                bl2 = true;
                break;
            }
        }
        if (this.a != 0L) {
            bl2 = false;
        }
        if (bl2) {
            boolean bl3;
            az az2 = new az(this.f, this.c);
            new az(this.f, this.c).p = true;
            az2.a = new b(az2, this.k);
            az2.a.a(this.j, this.a, this.b);
            az2.a(this.a, this.b, true);
            if (this.a != null) {
                if (this.g - this.e == 0) {
                    this.a.a(new byte[]{1, 2, 3, 4, 5}, false, false, (byte)5);
                } else if (this.e == 1) {
                    this.a.a(new byte[]{5, 4, 3, 2, 1, 0}, false, false, (byte)5);
                }
            }
            az az3 = az2;
            o o2 = this;
            if (o2.a != null) {
                for (int n3 = 0; n3 < o2.a.length; n3 = (int)((byte)(n3 + 1))) {
                    if (o2.a[n3] != null) continue;
                    o2.a[n3] = az3;
                    bl3 = true;
                    break;
                }
            } else {
                bl3 = false;
            }
            this.a = this.i * 25;
            this.e = (byte)(this.e - 1);
            if (az2.a.c()) {
                this.e = 0;
            }
            if (this.e < 0) {
                this.e = 0;
            }
        }
    }
}

