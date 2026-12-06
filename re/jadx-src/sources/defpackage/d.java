package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.bluetooth.ServiceRecord;
import javax.microedition.io.Connector;
import javax.microedition.io.StreamConnection;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:d.class */
final class d extends Thread {
    private final bd a;

    d(bd bdVar) {
        this.a = bdVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.a.a = 4;
        try {
            bd bdVar = this.a;
            String string = new StringBuffer().append("btspp://localhost:").append(ad.a.toString()).toString();
            bd.a(bdVar, string.startsWith("sms") ? new XConnection() : Connector.open(string));
            this.a.f258a = bd.m69a(this.a).getRecord(bd.m68a(this.a)).getConnectionURL(0, false);
            new StringBuffer().append("myurl='").append(this.a.f258a).append("'").toString();
            boolean z = false;
            StreamConnection streamConnection = null;
            for (int size = bd.m71a(this.a).size() - 1; size >= 0; size--) {
                ServiceRecord serviceRecord = (ServiceRecord) bd.m71a(this.a).elementAt(size);
                new StringBuffer().append("cts rec").append(size).toString();
                try {
                    String connectionURL = serviceRecord.getConnectionURL(0, false);
                    new StringBuffer().append("cts url='").append(connectionURL).append("'").toString();
                    streamConnection = (StreamConnection) (connectionURL.startsWith("sms") ? new XConnection() : Connector.open(connectionURL));
                    if (!bd.c(this.a)) {
                        OutputStream outputStreamOpenOutputStream = streamConnection.openOutputStream();
                        InputStream inputStreamOpenInputStream = streamConnection.openInputStream();
                        outputStreamOpenOutputStream.write(be.a(3));
                        byte[] bArr = {(byte) this.a.f258a.length()};
                        outputStreamOpenOutputStream.write(bArr);
                        outputStreamOpenOutputStream.write(this.a.f258a.getBytes());
                        bArr[0] = be.f302g;
                        outputStreamOpenOutputStream.write(bArr);
                        outputStreamOpenOutputStream.flush();
                        byte[] bArr2 = new byte[4];
                        inputStreamOpenInputStream.read(bArr2);
                        if (!bd.c(this.a)) {
                            int iA = be.a(bArr2[0], bArr2[1], bArr2[2], bArr2[3]);
                            new StringBuffer().append("rd ver=").append(iA).toString();
                            if (iA != 0) {
                                if (iA > 3) {
                                    bd.c(this.a, true);
                                    bd.m70a(this.a).mo126a(9);
                                    return;
                                } else if (iA < 3) {
                                    bd.c(this.a, true);
                                    bd.m70a(this.a).mo126a(10);
                                    return;
                                }
                            }
                            Thread.sleep(3000L);
                            z = true;
                            break;
                        }
                        return;
                    }
                    try {
                        streamConnection.close();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (IOException e) {
                    new StringBuffer().append("cts conn ex ").append(e).toString();
                } catch (Exception e2) {
                    new StringBuffer().append("cts conn ex ").append(e2).toString();
                    bd.c(this.a, true);
                    bd.m70a(this.a).mo126a(4);
                    return;
                }
            }
            try {
                streamConnection.close();
            } catch (Exception unused2) {
            }
            if (!z) {
                bd.m67b(this.a);
                return;
            }
            this.a.a = 5;
            while (!bd.c(this.a) && this.a.a == 5) {
                try {
                    StreamConnection streamConnectionAcceptAndOpen = bd.m68a(this.a).acceptAndOpen();
                    if (bd.c(this.a) || this.a.a != 5) {
                        try {
                            streamConnectionAcceptAndOpen.close();
                        } catch (Exception unused3) {
                        }
                        bd.m72c(this.a);
                        return;
                    }
                    try {
                        this.a.f323a = new p(bd.m73a(this.a), streamConnectionAcceptAndOpen.openInputStream(), streamConnectionAcceptAndOpen.openOutputStream());
                        bd.a(this.a, streamConnectionAcceptAndOpen);
                        bd.m72c(this.a);
                        return;
                    } catch (Exception e3) {
                        new StringBuffer().append("cts CC ex ").append(e3).toString();
                        try {
                            streamConnectionAcceptAndOpen.close();
                        } catch (Exception unused4) {
                        }
                        Thread.yield();
                    }
                } catch (Exception e4) {
                    if (bd.c(this.a)) {
                        return;
                    }
                    new StringBuffer().append("cts acpt ex ").append(e4).toString();
                    Thread.yield();
                }
            }
        } catch (Exception e5) {
            new StringBuffer().append("cts notif ex ").append(e5).toString();
            bd.c(this.a, true);
            bd.m70a(this.a).mo126a(4);
        }
    }
}
