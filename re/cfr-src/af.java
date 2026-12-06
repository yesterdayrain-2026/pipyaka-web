/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
abstract class af {
    public int a;
    public boolean b;
    protected Vector a;
    protected ac a;
    protected j a = new Vector();

    public af(ac ac2, j j2) {
        this.a = ac2;
        this.a = j2;
    }

    public int a() {
        return this.a.size();
    }

    abstract void c();

    public final void e() {
        byte[] byArray = new byte[]{110};
        this.a(byArray);
        this.h();
    }

    public final void f() {
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            bu bu2 = (bu)this.a.elementAt(i2);
            bu2.j();
        }
    }

    public final void g() {
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            bu bu2 = (bu)this.a.elementAt(i2);
            bu2.k();
        }
    }

    public final byte a(byte by) {
        bu bu2 = (bu)this.a.elementAt(by - 2);
        return bu2.a;
    }

    public final void h() {
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            bu bu2 = (bu)this.a.elementAt(i2);
            bu2.f();
        }
    }

    public final void i() {
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            bu bu2 = (bu)this.a.elementAt(i2);
            bu2.g();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected final void j() {
        af af2 = this;
        synchronized (af2) {
            this.notify();
            while (this.a.size() != 0) {
                p p2 = (p)this.a.elementAt(0);
                this.a.removeElementAt(0);
                p2.a();
            }
            return;
        }
    }

    abstract void a(bu var1, byte[] var2);

    abstract void a(byte[] var1);

    abstract void a(byte[] var1, byte var2);

    abstract void a(int var1, byte[] var2);

    public void b() {
    }

    public void a(String string, int n2, byte[] byArray, byte by, boolean bl2, boolean bl3) {
    }

    public final int b() {
        if (this.a != null) {
            int n2 = 0;
            for (int i2 = 0; i2 < this.a.size(); ++i2) {
                n2 += ((bu)this.a.elementAt((int)i2)).a.size();
            }
            return n2;
        }
        return 0;
    }
}

