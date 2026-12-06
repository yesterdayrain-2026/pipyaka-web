/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class r {
    public String a;
    public byte a;
    public String b;
    public byte b = "";

    public r(aw aw2, String string) {
        this.a = string;
    }

    public final void a(byte by) {
        this.b = 0;
        this.a = by;
    }

    public r(aw aw2, Vector vector, ByteArrayInputStream byteArrayInputStream) {
        int n2 = byteArrayInputStream.read();
        if (n2 <= 0) {
            throw new IOException();
        }
        byte[] byArray = new byte[n2];
        byteArrayInputStream.read(byArray);
        this.a = new String(byArray);
        this.b = (byte)byteArrayInputStream.read();
        if (this.b == 0) {
            this.a = (byte)byteArrayInputStream.read();
        } else if (this.b == 1) {
            int n3 = byteArrayInputStream.read();
            byte[] byArray2 = new byte[n3];
            byteArrayInputStream.read(byArray2);
            this.b = new String(byArray2);
        }
        vector.addElement(this);
    }

    static String a(r r2) {
        if (r2.b == 0) {
            return "" + r2.a;
        }
        if (r2.b == 1) {
            return r2.b;
        }
        return "";
    }
}

