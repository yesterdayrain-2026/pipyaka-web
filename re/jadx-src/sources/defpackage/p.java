package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:p.class */
public final class p extends bu {
    private InputStream a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private OutputStream f703a;
    private boolean b;

    public p(ac acVar, InputStream inputStream, OutputStream outputStream) {
        super(acVar);
        this.b = false;
        this.a = inputStream;
        this.f703a = outputStream;
        d();
        if (!acVar.mo94a()) {
            e();
        } else if (this.f579a != 0) {
            byte b = -1;
            if (this.f579a < 3) {
                b = 9;
            } else if (this.f579a > 3) {
                b = 10;
            }
            if (b != -1) {
                a(new byte[]{111, b});
                try {
                    b();
                } catch (IOException unused) {
                }
                i();
            }
        }
        acVar.a("c");
    }

    @Override // defpackage.bu
    public final void a() {
        this.f582a = false;
        try {
            this.a.close();
        } catch (Exception unused) {
        }
        try {
            this.f703a.close();
        } catch (Exception unused2) {
        }
    }

    @Override // defpackage.bu
    protected final void b() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (this.f583a.size() > 0) {
            byte[] bArr = (byte[]) this.f583a.elementAt(0);
            this.f583a.removeElementAt(0);
            if (bArr.length > 0) {
                byteArrayOutputStream.write(be.a(bArr.length));
                byteArrayOutputStream.write(bArr);
            }
        }
        if (byteArrayOutputStream.size() > 0) {
            this.f703a.write(byteArrayOutputStream.toByteArray());
            this.f703a.flush();
        }
    }

    @Override // defpackage.bu
    protected final void c() {
        if (this.b) {
            return;
        }
        this.b = true;
        byte[] bArr = new byte[4];
        c(bArr);
        byte[] bArr2 = new byte[be.a(bArr)];
        c(bArr2);
        b(bArr2);
        this.b = false;
    }

    private void c(byte[] bArr) {
        int i = 0;
        byte[] bArr2 = new byte[1];
        do {
            if (this.a.read(bArr2) > 0) {
                bArr[i] = bArr2[0];
                i++;
            }
        } while (i != bArr.length);
    }
}
