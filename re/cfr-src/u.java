/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u
extends k {
    private int i = 0;
    private int j = 0;
    public int h = 0;

    public u(k k2) {
        super(k2);
    }

    public int a() {
        return this.i;
    }

    public void a(int n2) {
        this.i = n2;
    }

    public int b() {
        return this.j;
    }

    public void b(int n2) {
        this.j = n2;
    }

    public void b(int n2, int n3) {
        this.i = n2;
        this.j = n3;
    }

    public void a() {
        this.a(this.i / 100, this.j / 100);
    }
}

