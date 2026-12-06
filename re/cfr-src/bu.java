/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
abstract class bu {
    private boolean b;
    private boolean c;
    public byte a;
    public int a;
    public int b;
    private long a;
    protected boolean a;
    protected Vector a;
    protected Vector b;
    private ao a;
    private ac a;
    private boolean d;
    private int[] a;
    private boolean[] a = new boolean[]{true};
    private boolean[] b = new boolean[]{false};

    public bu(ac ac2) {
        this.a = ac2;
        this.a = new Vector();
        this.b = new Vector();
    }

    public final void d() {
        this.a = true;
        this.a = new ao(this);
        this.a.start();
    }

    public final void a(int n2) {
        this.a = new int[n2 + 1];
        this.a = new boolean[n2 + 1];
        this.b = new boolean[n2 + 1];
        for (int i2 = 0; i2 <= n2; ++i2) {
            this.a[i2] = 0;
            this.a[i2] = true;
            this.b[i2] = false;
        }
        this.d = true;
    }

    abstract void a();

    public final void a(byte[] byArray) {
        if (this.a && byArray != null && byArray.length > 0) {
            this.a.addElement(byArray);
        }
    }

    protected final void e() {
        Object var2_1 = null;
        long l2 = 0L;
        Object var5_3 = null;
        this.a = l2 = bi._n();
        byte[] byArray = new byte[1];
        byte[] byArray2 = byArray;
        byArray[0] = 102;
        this.a(byArray2);
    }

    abstract void b();

    abstract void c();

    public final void f() {
        if (!this.a) {
            return;
        }
        try {
            this.b();
            return;
        }
        catch (IOException iOException) {
            if (be.a != null) {
                String cfr_ignored_0 = "WRITE: " + iOException;
            }
            String cfr_ignored_1 = "S Exception " + iOException;
            this.h();
            return;
        }
    }

    public final void g() {
        if (!this.a) {
            return;
        }
        if (this.b.size() == 0) {
            return;
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        try {
            block19: {
                for (n3 = 0; n3 < this.a.length; ++n3) {
                    this.a[n3] = true;
                }
                n3 = 0;
                n4 = 1;
                while (n3 < this.b.size()) {
                    Object object = (byte[])this.b.elementAt(n3);
                    n4 = 2;
                    n2 = !this.d ? 0 : this.a.a((byte[])object);
                    n4 = 3;
                    if (n2 >= this.a.length) {
                        n2 = 0;
                    }
                    if (n2 != 0) {
                        if (this.b[n2]) {
                            n4 = 4;
                            if (object[0] == 15) {
                                this.a.a((byte[])object, false);
                                n4 = 5;
                                this.b[n2] = false;
                                n4 = 6;
                            }
                            this.b.removeElementAt(n3);
                            n4 = 7;
                            continue;
                        }
                        if (!this.a[n2]) {
                            n4 = 8;
                            ++n3;
                            continue;
                        }
                    }
                    n4 = 9;
                    if (!this.a.a((byte[])object, false)) {
                        n4 = 10;
                        if (n2 != 0) {
                            this.a[n2] = false;
                            if (!this.a.b()) {
                                int n5 = n2;
                                this.a[n5] = this.a[n5] + 1;
                            }
                            n4 = 11;
                            if (this.a[n2] > 50) {
                                n4 = 12;
                                this.a[n2] = 0;
                                this.b[n2] = true;
                                n4 = 13;
                                if (this.a.a()) {
                                    bi.a.a((byte)n2, (byte)n2, (byte)1);
                                } else {
                                    byte by = (byte)n2;
                                    object = this;
                                    String cfr_ignored_0 = "S" + by;
                                    byte[] byArray = new byte[3];
                                    byte[] byArray2 = byArray;
                                    byArray[0] = 14;
                                    byArray2[1] = by;
                                    byArray2[2] = (byte)((bu)object).b;
                                    ((bu)object).a(byArray2);
                                }
                                break block19;
                            }
                        } else {
                            n4 = 15;
                            ++n3;
                        }
                    } else {
                        n4 = 16;
                        this.a[n2] = 0;
                        this.b.removeElementAt(n3);
                    }
                    n4 = 17;
                }
                return;
            }
            n4 = 14;
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "!!! " + n3 + "/" + this.b.size() + " " + n2 + " " + n4;
        }
    }

    protected final void b(byte[] object) {
        Object var4_2 = null;
        long l2 = 0L;
        Object var7_4 = null;
        l2 = bi._n();
        if (object[0] == 111) {
            be.a.a(object[1]);
            this.i();
            return;
        }
        if (object[0] == 107) {
            if (this.a.a() && this.b != -1) {
                this.a.a(this.b, false);
            }
            this.b = false;
            if (!this.a.b()) {
                this.c = false;
                String cfr_ignored_0 = "send sync to: " + object[1];
                bi.a.b(object[1]);
            }
            return;
        }
        if (object[0] == 110) {
            this.a.a(2);
            this.a();
            return;
        }
        if (object[0] == 105) {
            this.a.a(1);
            if (!this.a.b()) {
                this.c = false;
                this.l();
            }
            return;
        }
        if (object[0] == 104 || object[0] == 106) {
            this.a.removeAllElements();
            this.b.removeAllElements();
            if (object[0] == 104) {
                this.a.a(0);
            } else {
                if (this.b != -1 && this.a.a()) {
                    this.a.a(this.b, true);
                }
                this.b = true;
            }
            this.c = true;
            return;
        }
        if (object[0] == 1) {
            this.a.a((byte[])object, false);
            return;
        }
        if (this.c) {
            return;
        }
        if (object[0] == 102) {
            byte[] byArray = new byte[1];
            object = byArray;
            byArray[0] = 103;
            this.a((byte[])object);
            return;
        }
        if (object[0] == 103) {
            var4_2 = null;
            l2 = 0L;
            var7_4 = null;
            l2 = bi._n();
            long l3 = l2 - this.a;
            this.a.a(l3);
            this.e();
            return;
        }
        bu bu2 = this;
        byte[] byArray = object;
        object = bu2;
        if (bu2.a) {
            object.b.addElement(byArray);
        }
    }

    protected final void h() {
        this.a.a("XC");
        this.i();
    }

    public final void i() {
        if (!this.a) {
            return;
        }
        this.a = false;
        if (this.a.a()) {
            if (this.b >= 0) {
                byte[] byArray = new byte[2];
                byte[] byArray2 = byArray;
                byArray[0] = 101;
                byArray2[1] = (byte)this.b;
                this.a.a(byArray2, false);
                this.a.a(byArray2);
            }
        } else {
            this.a.a(2);
        }
        this.a();
    }

    public final void j() {
        bu bu2 = this;
        byte[] byArray = new byte[]{bu2.a.a() ? (byte)104 : 106};
        bu2.a(byArray);
        this.f();
        this.b.removeAllElements();
        this.c = true;
    }

    public final void k() {
        Object var2_1 = null;
        long l2 = 0L;
        Object var5_3 = null;
        l2 = bi._n();
        if (this.a.a()) {
            byte[] byArray = new byte[1];
            byte[] byArray2 = byArray;
            byArray[0] = 105;
            this.a(byArray2);
            if (!this.b) {
                this.c = false;
            }
            String cfr_ignored_0 = "send sync to " + this.b;
            bi.a.b((byte)this.b);
            return;
        }
        this.c = false;
        this.l();
    }

    private void l() {
        byte[] byArray = new byte[2];
        byte[] byArray2 = byArray;
        byArray[0] = 107;
        byArray2[1] = (byte)this.b;
        this.a(byArray2);
        this.e();
    }
}

