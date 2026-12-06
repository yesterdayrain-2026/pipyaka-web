package defpackage;

import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bu.class */
abstract class bu {
    private boolean b;
    private boolean c;
    public byte a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f579a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f581a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ao f585a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ac f586a;
    private boolean d;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f580b = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected boolean f582a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int[] f587a = {0};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean[] f588a = {true};

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean[] f589b = {false};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Vector f583a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected Vector f584b = new Vector();

    public bu(ac acVar) {
        this.f586a = acVar;
    }

    public final void d() {
        this.f582a = true;
        this.f585a = new ao(this);
        this.f585a.start();
    }

    public final void a(int i) {
        this.f587a = new int[i + 1];
        this.f588a = new boolean[i + 1];
        this.f589b = new boolean[i + 1];
        for (int i2 = 0; i2 <= i; i2++) {
            this.f587a[i2] = 0;
            this.f588a[i2] = true;
            this.f589b[i2] = false;
        }
        this.d = true;
    }

    abstract void a();

    public final void a(byte[] bArr) {
        if (!this.f582a || bArr == null || bArr.length <= 0) {
            return;
        }
        this.f583a.addElement(bArr);
    }

    protected final void e() {
        this.f581a = bi._n();
        a(new byte[]{102});
    }

    abstract void b();

    abstract void c();

    public final void f() {
        if (this.f582a) {
            try {
                b();
            } catch (IOException e) {
                if (be.f270a != null) {
                    new StringBuffer().append("WRITE: ").append(e).toString();
                }
                new StringBuffer().append("S Exception ").append(e).toString();
                h();
            }
        }
    }

    public final void g() {
        if (this.f582a && this.f584b.size() != 0) {
            for (int i = 0; i < this.f588a.length; i++) {
                try {
                    this.f588a[i] = true;
                } catch (Exception unused) {
                    new StringBuffer().append("!!! ").append(i).append("/").append(this.f584b.size()).append(" ").append(0).append(" ").append(0).toString();
                    return;
                }
            }
            int i2 = 0;
            while (i2 < this.f584b.size()) {
                byte[] bArr = (byte[]) this.f584b.elementAt(i2);
                int iMo4a = !this.d ? 0 : this.f586a.mo4a(bArr);
                if (iMo4a >= this.f588a.length) {
                    iMo4a = 0;
                }
                if (iMo4a != 0) {
                    if (this.f589b[iMo4a]) {
                        if (bArr[0] == 15) {
                            this.f586a.a(bArr, false);
                            this.f589b[iMo4a] = false;
                        }
                        this.f584b.removeElementAt(i2);
                    } else if (!this.f588a[iMo4a]) {
                        i2++;
                    }
                }
                if (this.f586a.a(bArr, false)) {
                    this.f587a[iMo4a] = 0;
                    this.f584b.removeElementAt(i2);
                } else if (iMo4a != 0) {
                    this.f588a[iMo4a] = false;
                    if (!this.f586a.b()) {
                        int[] iArr = this.f587a;
                        int i3 = iMo4a;
                        iArr[i3] = iArr[i3] + 1;
                    }
                    if (this.f587a[iMo4a] > 50) {
                        this.f587a[iMo4a] = 0;
                        this.f589b[iMo4a] = true;
                        if (this.f586a.mo94a()) {
                            bi.f341a.a((byte) iMo4a, (byte) iMo4a, (byte) 1);
                        } else {
                            byte b = (byte) iMo4a;
                            new StringBuffer().append("S").append((int) b).toString();
                            a(new byte[]{14, b, (byte) this.f580b});
                        }
                        return;
                    }
                } else {
                    i2++;
                }
            }
        }
    }

    protected final void b(byte[] bArr) {
        bi._n();
        if (bArr[0] == 111) {
            be.f270a.mo126a((int) bArr[1]);
            i();
            return;
        }
        if (bArr[0] == 107) {
            if (this.f586a.mo94a() && this.f580b != -1) {
                this.f586a.a(this.f580b, false);
            }
            this.b = false;
            if (this.f586a.b()) {
                return;
            }
            this.c = false;
            new StringBuffer().append("send sync to: ").append((int) bArr[1]).toString();
            bi.f341a.m96b(bArr[1]);
            return;
        }
        if (bArr[0] == 110) {
            this.f586a.a(2);
            a();
            return;
        }
        if (bArr[0] == 105) {
            this.f586a.a(1);
            if (this.f586a.b()) {
                return;
            }
            this.c = false;
            l();
            return;
        }
        if (bArr[0] == 104 || bArr[0] == 106) {
            this.f583a.removeAllElements();
            this.f584b.removeAllElements();
            if (bArr[0] == 104) {
                this.f586a.a(0);
            } else {
                if (this.f580b != -1 && this.f586a.mo94a()) {
                    this.f586a.a(this.f580b, true);
                }
                this.b = true;
            }
            this.c = true;
            return;
        }
        if (bArr[0] == 1) {
            this.f586a.a(bArr, false);
            return;
        }
        if (this.c) {
            return;
        }
        if (bArr[0] == 102) {
            a(new byte[]{103});
            return;
        }
        if (bArr[0] == 103) {
            this.f586a.a(bi._n() - this.f581a);
            e();
        } else if (this.f582a) {
            this.f584b.addElement(bArr);
        }
    }

    protected final void h() {
        this.f586a.a("XC");
        i();
    }

    public final void i() {
        if (this.f582a) {
            this.f582a = false;
            if (!this.f586a.mo94a()) {
                this.f586a.a(2);
            } else if (this.f580b >= 0) {
                byte[] bArr = {101, (byte) this.f580b};
                this.f586a.a(bArr, false);
                this.f586a.a(bArr);
            }
            a();
        }
    }

    public final void j() {
        byte[] bArr = new byte[1];
        if (this.f586a.mo94a()) {
            bArr[0] = 104;
        } else {
            bArr[0] = 106;
        }
        a(bArr);
        f();
        this.f584b.removeAllElements();
        this.c = true;
    }

    public final void k() {
        bi._n();
        if (!this.f586a.mo94a()) {
            this.c = false;
            l();
            return;
        }
        a(new byte[]{105});
        if (!this.b) {
            this.c = false;
        }
        new StringBuffer().append("send sync to ").append(this.f580b).toString();
        bi.f341a.m96b((byte) this.f580b);
    }

    private void l() {
        a(new byte[]{107, (byte) this.f580b});
        e();
    }
}
