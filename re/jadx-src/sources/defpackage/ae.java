package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ae.class */
public final class ae {
    public int a;
    public int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private k f27a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public i f28a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f29a;
    public int c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f30a;
    public int d;
    public int e;

    public ae(k kVar, byte b, int i, int i2, int i3) {
        this.f27a = kVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.f29a = b;
        this.f30a = false;
        this.d = this.f27a.c;
        this.e = this.f27a.d;
        if (bi.f413g != null) {
            bi.f413g.addElement(this);
        }
    }

    public ae(i iVar, int i, int i2, int i3, boolean z) {
        this.f28a = iVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.f30a = z;
        this.d = this.f28a.f610a;
        this.e = this.f28a.b;
        if (bi.f413g != null) {
            bi.f413g.addElement(this);
        }
    }

    public static byte a(byte b, byte b2) {
        byte b3 = 0;
        if (bi.f413g != null) {
            for (int i = 0; i < bi.f413g.size(); i++) {
                if (((ae) bi.f413g.elementAt(i)).a / 30 == b && ((ae) bi.f413g.elementAt(i)).b / 30 == b2) {
                    b3 = (byte) (b3 + 1);
                }
            }
        }
        return b3;
    }

    public final void a(Graphics graphics) {
        if (this.f27a == null) {
            if (this.f28a != null) {
                this.f28a.a(graphics, this.a - bi.f449j, this.b - bi.f450k);
            }
        } else {
            this.f27a.a = this.f29a;
            this.f27a.a((this.a - bi.f449j) - (this.f27a.c / 2), (this.b - bi.f450k) - (this.f27a.d / 2));
            this.f27a.a(graphics);
        }
    }
}
