package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.media.Control;
import javax.microedition.media.protocol.ContentDescriptor;
import javax.microedition.media.protocol.SourceStream;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bc.class */
public final class bc implements SourceStream {
    public long a;
    private long b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ContentDescriptor f244a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f245a;

    public bc(String str, String str2) {
        this.a = 0L;
        this.b = 0L;
        this.f245a = null;
        try {
            this.f244a = new ContentDescriptor(str2);
            InputStream inputStream_m = bi._m(getClass(), str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[128];
            if (inputStream_m == null) {
                new StringBuffer().append("!!! not found: ").append(str).toString();
            }
            while (true) {
                int i = inputStream_m.read(bArr);
                if (i <= 0) {
                    this.f245a = byteArrayOutputStream.toByteArray();
                    this.b = this.f245a.length;
                    this.a = 0L;
                    new StringBuffer().append("stream created. size = ").append(this.b).toString();
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {
            new StringBuffer().append("MS in const ").append(e).toString();
        }
    }

    public final ContentDescriptor getContentDescriptor() {
        return this.f244a;
    }

    public final long getContentLength() {
        return this.b;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException();
        }
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.a + ((long) i2) > this.b ? (int) (this.b - this.a) : i2;
        if (i3 <= 0) {
            return -1;
        }
        System.arraycopy(this.f245a, (int) this.a, bArr, i, i3);
        this.a += (long) i3;
        return i3;
    }

    public final Control getControl(String str) {
        return null;
    }

    public final Control[] getControls() {
        return null;
    }

    public final int getTransferSize() {
        return -1;
    }

    public final long seek(long j) {
        if (j >= this.b) {
            j = this.b - 1;
        }
        if (j < 0) {
            j = 0;
        }
        this.a = j;
        return this.a;
    }

    public final long tell() {
        return this.a;
    }

    public final int getSeekType() {
        return 2;
    }
}
