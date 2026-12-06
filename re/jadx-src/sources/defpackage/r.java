package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:r.class */
final class r {
    public String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f711a;
    public String b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public byte f712b;

    public r(aw awVar, String str) {
        this.b = "";
        this.a = str;
    }

    public final void a(byte b) {
        this.f712b = (byte) 0;
        this.f711a = b;
    }

    public r(aw awVar, Vector vector, ByteArrayInputStream byteArrayInputStream) throws IOException {
        this.b = "";
        int i = byteArrayInputStream.read();
        if (i <= 0) {
            throw new IOException();
        }
        byte[] bArr = new byte[i];
        byteArrayInputStream.read(bArr);
        this.a = new String(bArr);
        this.f712b = (byte) byteArrayInputStream.read();
        if (this.f712b == 0) {
            this.f711a = (byte) byteArrayInputStream.read();
        } else if (this.f712b == 1) {
            byte[] bArr2 = new byte[byteArrayInputStream.read()];
            byteArrayInputStream.read(bArr2);
            this.b = new String(bArr2);
        }
        vector.addElement(this);
    }

    static String a(r rVar) {
        if (rVar.f712b == 0) {
            return new StringBuffer().append("").append((int) rVar.f711a).toString();
        }
        return rVar.f712b == 1 ? rVar.b : "";
    }
}
