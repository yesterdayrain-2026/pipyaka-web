package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.StreamConnection;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ah.class */
final class ah extends Thread {
    private final ad a;

    ah(ad adVar) {
        this.a = adVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.a.a();
        while (this.a.f23a && !this.a.b) {
            try {
                StreamConnection streamConnectionAcceptAndOpen = ad.a(this.a).acceptAndOpen();
                if (this.a.f23a && !this.a.b) {
                    this.a.d();
                    try {
                        InputStream inputStreamOpenInputStream = streamConnectionAcceptAndOpen.openInputStream();
                        OutputStream outputStreamOpenOutputStream = streamConnectionAcceptAndOpen.openOutputStream();
                        outputStreamOpenOutputStream.write(be.a(3));
                        outputStreamOpenOutputStream.flush();
                        while (true) {
                            byte[] bArr = new byte[4];
                            inputStreamOpenInputStream.read(bArr);
                            if (this.a.b || !this.a.f23a) {
                                return;
                            }
                            int iA = be.a(bArr[0], bArr[1], bArr[2], bArr[3]);
                            boolean z = iA == 3;
                            int i = inputStreamOpenInputStream.read();
                            new StringBuffer().append("prc len=").append(i).toString();
                            if (this.a.b || !this.a.f23a) {
                                return;
                            }
                            if (i > 0) {
                                byte[] bArr2 = new byte[i];
                                inputStreamOpenInputStream.read(bArr2);
                                String str = new String(bArr2);
                                byte[] bArr3 = new byte[1];
                                inputStreamOpenInputStream.read(bArr3);
                                byte b = bArr3[0];
                                new StringBuffer().append("prc url='").append(str).append("'").toString();
                                Thread.sleep(3000L);
                                if (z) {
                                    String strA = ad.a(str);
                                    for (int i2 = 0; i2 < ad.m7a(this.a).size(); i2++) {
                                        if (strA.equals(ad.a(((bh) ad.m7a(this.a).elementAt(i2)).a))) {
                                            ad.m7a(this.a).removeElementAt(i2);
                                            break;
                                        }
                                    }
                                    ad.m7a(this.a).addElement(new bh(this.a, str, iA, b));
                                }
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (Exception unused) {
                                }
                                try {
                                    outputStreamOpenOutputStream.close();
                                    break;
                                } catch (Exception unused2) {
                                    break;
                                }
                            }
                            Thread.yield();
                        }
                    } catch (Exception e) {
                        new StringBuffer().append("prc ex ").append(e).toString();
                    }
                    try {
                        streamConnectionAcceptAndOpen.close();
                    } catch (Exception unused3) {
                    }
                    this.a.a();
                }
                Thread.yield();
            } catch (Exception e2) {
                if (!this.a.f23a || this.a.b) {
                    return;
                }
                new StringBuffer().append("lst ex ").append(e2).toString();
                Thread.yield();
            }
        }
    }
}
