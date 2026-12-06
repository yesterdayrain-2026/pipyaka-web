package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ag.class */
public final class ag {
    public byte a;
    public byte b;
    public byte c;
    public byte d;
    public byte e;
    public byte f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f34a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f35a;

    public ag(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9, byte b10, byte b11) {
        this.c = b;
        this.a = b2;
        this.b = b3;
        this.d = b4;
        this.e = b5;
    }

    public static ag a(byte b, byte b2) {
        if (bi.f409c == null || bi.f409c.size() <= 0) {
            return null;
        }
        for (int i = 0; i < bi.f409c.size(); i++) {
            if (((ag) bi.f409c.elementAt(i)).a == b && ((ag) bi.f409c.elementAt(i)).b == b2) {
                return (ag) bi.f409c.elementAt(i);
            }
        }
        return null;
    }
}
