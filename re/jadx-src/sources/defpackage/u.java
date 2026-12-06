package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:u.class */
public class u extends k {
    private int i;
    private int j;
    public int h;

    public u(k kVar) {
        super(kVar);
        this.i = 0;
        this.j = 0;
        this.h = 0;
    }

    public int a() {
        return this.i;
    }

    public void a(int i) {
        this.i = i;
    }

    public int b() {
        return this.j;
    }

    public void b(int i) {
        this.j = i;
    }

    public void b(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    /* JADX INFO: renamed from: a */
    public void mo144a() {
        a(this.i / 100, this.j / 100);
    }
}
