/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ag {
    public byte a;
    public byte b;
    public byte c;
    public byte d;
    public byte e;
    public byte f;
    public boolean a;
    public long a;

    public ag(byte by, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7, byte by8, byte by9, byte by10, byte by11) {
        this.c = by;
        this.a = by2;
        this.b = by3;
        this.d = by4;
        this.e = by5;
    }

    public static ag a(byte by, byte by2) {
        if (bi.c != null && bi.c.size() > 0) {
            for (int i2 = 0; i2 < bi.c.size(); ++i2) {
                if (((ag)bi.c.elementAt((int)i2)).a != by || ((ag)bi.c.elementAt((int)i2)).b != by2) continue;
                return (ag)bi.c.elementAt(i2);
            }
        }
        return null;
    }
}

