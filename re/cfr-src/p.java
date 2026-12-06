/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class p
extends bu {
    private InputStream a;
    private OutputStream a;
    private boolean b = false;

    public p(ac ac2, InputStream inputStream, OutputStream outputStream) {
        super(ac2);
        this.a = inputStream;
        this.a = outputStream;
        this.d();
        if (!ac2.a()) {
            this.e();
        } else if (this.a != false) {
            byte by = -1;
            if (this.a < 3) {
                by = 9;
            } else if (this.a > 3) {
                by = 10;
            }
            if (by != -1) {
                this.a(new byte[]{111, by});
                try {
                    this.b();
                }
                catch (IOException iOException) {}
                this.i();
            }
        }
        ac2.a("c");
    }

    public final void a() {
        this.a = (InputStream)false;
        try {
            this.a.close();
        }
        catch (Exception exception) {}
        try {
            this.a.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected final void b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (((Vector)((Object)this.a)).size() > 0) {
            byte[] byArray = (byte[])((Vector)((Object)this.a)).elementAt(0);
            ((Vector)((Object)this.a)).removeElementAt(0);
            if (byArray.length <= 0) continue;
            byteArrayOutputStream.write(be.a(byArray.length));
            byteArrayOutputStream.write(byArray);
        }
        if (byteArrayOutputStream.size() > 0) {
            this.a.write(byteArrayOutputStream.toByteArray());
            this.a.flush();
        }
    }

    protected final void c() {
        if (this.b) {
            return;
        }
        this.b = true;
        byte[] byArray = new byte[4];
        this.c(byArray);
        byArray = new byte[be.a(byArray)];
        this.c(byArray);
        this.b(byArray);
        this.b = false;
    }

    private void c(byte[] byArray) {
        int n2 = 0;
        byte[] byArray2 = new byte[1];
        do {
            int n3;
            if ((n3 = this.a.read(byArray2)) <= 0) continue;
            byArray[n2] = byArray2[0];
            ++n2;
        } while (n2 != byArray.length);
    }
}

