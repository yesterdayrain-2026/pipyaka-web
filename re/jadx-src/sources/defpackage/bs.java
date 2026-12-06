package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bs.class */
public final class bs extends ax {
    public static int a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static byte[] f567a = {4, 5, 6, 7};
    private static byte[] b = {0, 1, 2, 3, 4};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f568a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte f569b;
    private byte c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public i f570a;
    private int d;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f571b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f572c;
    private int e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f573a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f574b;

    public bs(byte b2, k kVar, int i, int i2, int i3, int i4, int i5) {
        super((byte) -1, (byte) -1, i2, i3);
        this.f568a = b2;
        this.f87h = i4;
        this.f88i = i5;
        this.e = 0;
        this.d = -1;
        switch (this.f568a) {
            case 0:
                this.f570a = new i(kVar);
                this.f570a.a((byte) 4, (byte) 2);
                this.f569b = (byte) 0;
                this.f571b = i + be.f312a.nextInt(25);
                this.e = 10;
                this.c = (byte) 3;
                break;
            case 1:
                this.f570a = new i(kVar);
                this.f570a.a(b, true, false, (byte) 1);
                this.f569b = (byte) 0;
                this.f571b = i;
                this.d = i;
                this.e = 1;
                this.c = (byte) 2;
                break;
        }
        if (bi.f412f != null) {
            bi.f412f.addElement(this);
            a++;
        }
    }

    @Override // defpackage.ax
    /* JADX INFO: renamed from: a */
    public final void mo30a() {
        super.mo30a();
        this.f570a.b();
        boolean z = false;
        if (this.d != -1) {
            this.d--;
            if (this.d < 0) {
                this.d = 0;
            }
        }
        if (this.f568a == 0) {
            if (this.f569b == 0 && !this.f570a.f611a) {
                this.f570a.a(f567a, true, false, this.c);
                this.f569b = (byte) 1;
                this.d = this.f571b;
            }
            if (this.f569b == 1 && this.d == 0) {
                this.f570a.a();
                this.f570a.a((byte) (this.f570a.a.g - 1), this.c);
                this.f569b = (byte) 2;
            }
            if (this.f569b == 2 && !this.f570a.f611a) {
                z = true;
            }
        } else if (this.f568a == 1) {
            if (this.f569b == 0 && this.d == 0) {
                this.f570a.a();
                this.f570a.a((byte) (this.f570a.a.g - 1), this.c);
                this.f569b = (byte) 1;
            }
            if (this.f569b == 1 && !this.f570a.f611a) {
                z = true;
            }
        }
        this.f572c += this.e;
        if (z) {
            this.f573a = true;
        }
    }

    @Override // defpackage.ax
    public final void a(Graphics graphics) {
        this.f570a.a(graphics, (this.f / 10) - bi.f449j, ((this.g / 10) - (this.f572c / 10)) - bi.f450k);
    }
}
