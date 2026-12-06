package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bp.class */
public final class bp extends ax {
    private ax a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f493a;
    private int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f494a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte f495b;
    private int c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ax f496b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private boolean f497c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f498a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f499b;
    private int d;

    public bp(ax axVar, int i, int i2, int i3, int i4, int i5, int i6, ax axVar2) {
        super((byte) -1, (byte) -1, i, i2);
        this.a = axVar;
        this.f493a = i3;
        this.b = i4;
        byte b = (byte) i5;
        this.f494a = b;
        this.f495b = b;
        this.c = i6;
        this.f496b = axVar2;
        this.f497c = true;
        if (bi.f418l != null) {
            bi.f418l.addElement(this);
        }
    }

    @Override // defpackage.ax
    /* JADX INFO: renamed from: a */
    public final void mo30a() {
        if (this.f499b) {
            return;
        }
        if (this.c != -1) {
            this.c--;
            if (this.c <= 0) {
                this.f498a = true;
            }
        }
        super.mo30a();
        if (this.a != null) {
            this.f = this.a.f;
            this.g = this.a.g;
            if (this.a instanceof az) {
                this.d = ((az) this.a).f151e;
            } else if (this.a instanceof c) {
                this.d = ((c) this.a).f602d;
            }
        }
        this.f495b = (byte) (this.f495b - 1);
        if (this.f495b <= 0) {
            int i = (this.f / 10) + this.f493a;
            int i2 = ((this.g / 10) - (this.d / 10)) + this.b;
            if (this.f496b != null && (this.f496b instanceof bs)) {
                bs bsVar = (bs) this.f496b;
                int iNextInt = bsVar.f571b;
                if (this.f497c && iNextInt >= 4) {
                    iNextInt -= be.f312a.nextInt(iNextInt / 2);
                }
                int iNextInt2 = bsVar.f87h;
                int i3 = bsVar.f88i;
                if (Math.abs(iNextInt2) > 2) {
                    int iAbs = Math.abs(iNextInt2);
                    iNextInt2 = be.f312a.nextInt(iAbs + 1) - be.f312a.nextInt(iAbs + 1);
                }
                new bs(bsVar.f568a, bsVar.f570a.a, iNextInt, i, i2, iNextInt2, i3);
            }
            this.f495b = this.f494a;
        }
    }
}
