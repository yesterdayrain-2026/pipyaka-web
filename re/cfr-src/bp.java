/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bp
extends ax {
    private ax a;
    private int a;
    private int b;
    private byte a;
    private byte b;
    private int c;
    private ax b;
    private boolean c;
    public boolean a;
    public boolean b;
    private int d;

    public bp(ax ax2, int n2, int n3, int n4, int n5, int n6, int n7, ax ax3) {
        super((byte)-1, (byte)-1, n2, n3);
        this.a = ax2;
        this.a = n4;
        this.b = n5;
        this.b = this.a = (byte)n6;
        this.c = n7;
        this.b = ax3;
        this.c = true;
        if (bi.l != null) {
            bi.l.addElement(this);
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        if (this.c != -1) {
            --this.c;
            if (this.c <= 0) {
                bp bp2 = this;
                this.a = true;
            }
        }
        super.a();
        if (this.a != null) {
            this.f = this.a.f;
            this.g = this.a.g;
            if (this.a instanceof az) {
                this.d = ((az)this.a).e;
            } else if (this.a instanceof c) {
                this.d = ((c)this.a).d;
            }
        }
        this.b = (byte)(this.b - 1);
        if (this.b <= 0) {
            bp bp3 = this;
            int n2 = bp3.f / 10 + this.a;
            bp3 = this;
            int n3 = bp3.g / 10 - this.d / 10 + this.b;
            if (this.b != null && this.b instanceof bs) {
                bs bs2 = (bs)this.b;
                int n4 = bs2.b;
                if (this.c && n4 >= 4) {
                    n4 -= be.a.nextInt(n4 / 2);
                }
                int n5 = bs2.h;
                int n6 = bs2.i;
                if (Math.abs(n5) > 2) {
                    n5 = Math.abs(n5);
                    n5 = be.a.nextInt(n5 + 1) - be.a.nextInt(n5 + 1);
                }
                new bs(bs2.a, bs2.a.a, n4, n2, n3, n5, n6);
            }
            this.b = this.a;
        }
    }
}

