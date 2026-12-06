/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.StreamConnection
 */
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.StreamConnection;

final class ah
extends Thread {
    private final ad a;

    ah(ad ad2) {
        this.a = ad2;
    }

    public final void run() {
        this.a.a();
        while (this.a.a && this.a.b == 0) {
            StreamConnection streamConnection;
            try {
                streamConnection = ad.a(this.a).acceptAndOpen();
            }
            catch (Exception exception) {
                if (this.a.a && this.a.b == 0) {
                    String cfr_ignored_0 = "lst ex " + exception;
                    Thread.yield();
                    continue;
                }
                return;
            }
            if (this.a.a && this.a.b == 0) {
                this.a.d();
                try {
                    int n2;
                    boolean bl2;
                    int n3;
                    InputStream inputStream = streamConnection.openInputStream();
                    OutputStream outputStream = streamConnection.openOutputStream();
                    outputStream.write(be.a(3));
                    outputStream.flush();
                    while (true) {
                        byte[] byArray = new byte[4];
                        inputStream.read(byArray);
                        if (this.a.b != 0 || !this.a.a) {
                            return;
                        }
                        n3 = be.a(byArray[0], byArray[1], byArray[2], byArray[3]);
                        bl2 = n3 == 3;
                        n2 = inputStream.read();
                        String cfr_ignored_1 = "prc len=" + n2;
                        if (this.a.b != 0 || !this.a.a) {
                            return;
                        }
                        if (n2 > 0) break;
                        Thread.yield();
                    }
                    byte[] byArray = new byte[n2];
                    inputStream.read(byArray);
                    String string = new String(byArray);
                    byArray = new byte[1];
                    inputStream.read(byArray);
                    byte by = byArray[0];
                    String cfr_ignored_2 = "prc url='" + string + "'";
                    Thread.sleep(3000L);
                    if (bl2) {
                        String string2 = ad.a(string);
                        for (int i2 = 0; i2 < ad.a(this.a).size(); ++i2) {
                            bh bh2 = (bh)ad.a(this.a).elementAt(i2);
                            if (!string2.equals(ad.a(bh2.a))) continue;
                            ad.a(this.a).removeElementAt(i2);
                            break;
                        }
                        ad.a(this.a).addElement(new bh(this.a, string, n3, by));
                    }
                    try {
                        inputStream.close();
                    }
                    catch (Exception exception) {}
                    try {
                        outputStream.close();
                    }
                    catch (Exception exception) {}
                }
                catch (Exception exception) {
                    String cfr_ignored_3 = "prc ex " + exception;
                }
                try {
                    streamConnection.close();
                }
                catch (Exception exception) {}
                this.a.a();
            }
            Thread.yield();
        }
    }
}

