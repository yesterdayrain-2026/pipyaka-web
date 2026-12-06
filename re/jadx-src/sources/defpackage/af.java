package defpackage;

import java.util.Vector;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:af.class */
abstract class af {
    public boolean b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected ac f32a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected j f33a;
    public int a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Vector f31a = new Vector();

    public af(ac acVar, j jVar) {
        this.f32a = acVar;
        this.f33a = jVar;
    }

    /* JADX INFO: renamed from: a */
    public int mo6a() {
        return this.f31a.size();
    }

    abstract void c();

    public final void e() {
        a(new byte[]{110});
        h();
    }

    public final void f() {
        for (int i = 0; i < this.f31a.size(); i++) {
            ((bu) this.f31a.elementAt(i)).j();
        }
    }

    public final void g() {
        for (int i = 0; i < this.f31a.size(); i++) {
            ((bu) this.f31a.elementAt(i)).k();
        }
    }

    public final byte a(byte b) {
        return ((bu) this.f31a.elementAt(b - 2)).a;
    }

    public final void h() {
        for (int i = 0; i < this.f31a.size(); i++) {
            ((bu) this.f31a.elementAt(i)).f();
        }
    }

    public final void i() {
        for (int i = 0; i < this.f31a.size(); i++) {
            ((bu) this.f31a.elementAt(i)).g();
        }
    }

    protected final void j() {
        synchronized (this) {
            notify();
            while (this.f31a.size() != 0) {
                p pVar = (p) this.f31a.elementAt(0);
                this.f31a.removeElementAt(0);
                pVar.a();
            }
        }
    }

    abstract void a(bu buVar, byte[] bArr);

    abstract void a(byte[] bArr);

    abstract void a(byte[] bArr, byte b);

    abstract void a(int i, byte[] bArr);

    public void b() {
    }

    public void a(String str, int i, byte[] bArr, byte b, boolean z, boolean z2) {
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final int m10b() {
        if (this.f31a == null) {
            return 0;
        }
        int size = 0;
        for (int i = 0; i < this.f31a.size(); i++) {
            size += ((bu) this.f31a.elementAt(i)).f583a.size();
        }
        return size;
    }
}
