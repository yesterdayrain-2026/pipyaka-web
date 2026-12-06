/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.LocalDevice
 *  javax.bluetooth.ServiceRecord
 *  javax.microedition.io.Connection
 *  javax.microedition.io.Connector
 *  javax.microedition.io.StreamConnection
 *  javax.microedition.io.StreamConnectionNotifier
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.ServiceRecord;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.microedition.io.StreamConnection;
import javax.microedition.io.StreamConnectionNotifier;

final class d
extends Thread {
    private final bd a;

    d(bd bd2) {
        this.a = bd2;
    }

    public final void run() {
        XConnection xConnection;
        XConnection xConnection2;
        Object var7_2;
        String string;
        this.a.a = (LocalDevice)4;
        try {
            string = "btspp://localhost:" + ad.a.toString();
            var7_2 = null;
            xConnection2 = null;
            xConnection = new XConnection();
            xConnection2 = string.startsWith("sms") ? xConnection : Connector.open((String)string);
            bd.a(this.a, (StreamConnectionNotifier)xConnection2);
            this.a.a = bd.a(this.a).getRecord((Connection)bd.a(this.a)).getConnectionURL(0, false);
            String cfr_ignored_0 = "myurl='" + this.a.a + "'";
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "cts notif ex " + exception;
            bd.c(this.a, true);
            bd.a(this.a).a(4);
            return;
        }
        boolean bl2 = false;
        StreamConnection streamConnection = null;
        for (int i2 = bd.a(this.a).size() - 1; i2 >= 0; --i2) {
            Object object = (ServiceRecord)bd.a(this.a).elementAt(i2);
            String cfr_ignored_2 = "cts rec" + i2;
            try {
                object = object.getConnectionURL(0, false);
                String cfr_ignored_3 = "cts url='" + (String)object + "'";
                string = object;
                var7_2 = null;
                xConnection2 = null;
                xConnection = new XConnection();
                xConnection2 = string.startsWith("sms") ? xConnection : Connector.open((String)string);
                streamConnection = (StreamConnection)xConnection2;
                if (bd.c(this.a)) {
                    try {
                        streamConnection.close();
                        return;
                    }
                    catch (Exception exception) {
                        return;
                    }
                }
                object = streamConnection.openOutputStream();
                InputStream inputStream = streamConnection.openInputStream();
                ((OutputStream)object).write(be.a(3));
                byte[] byArray = new byte[1];
                byte[] byArray2 = byArray;
                byArray[0] = (byte)this.a.a.length();
                ((OutputStream)object).write(byArray2);
                ((OutputStream)object).write(this.a.a.getBytes());
                byArray2[0] = be.g;
                ((OutputStream)object).write(byArray2);
                ((OutputStream)object).flush();
                byArray2 = new byte[4];
                inputStream.read(byArray2);
                if (bd.c(this.a)) {
                    return;
                }
                int n2 = be.a(byArray2[0], byArray2[1], byArray2[2], byArray2[3]);
                String cfr_ignored_4 = "rd ver=" + n2;
                if (n2 != 0) {
                    if (n2 > 3) {
                        bd.c(this.a, true);
                        bd.a(this.a).a(9);
                        return;
                    }
                    if (n2 < 3) {
                        bd.c(this.a, true);
                        bd.a(this.a).a(10);
                        return;
                    }
                }
                Thread.sleep(3000L);
                bl2 = true;
                break;
            }
            catch (IOException iOException) {
                String cfr_ignored_5 = "cts conn ex " + iOException;
                continue;
            }
            catch (Exception exception) {
                String cfr_ignored_6 = "cts conn ex " + exception;
                bd.c(this.a, true);
                bd.a(this.a).a(4);
                return;
            }
        }
        try {
            streamConnection.close();
        }
        catch (Exception exception) {}
        if (bl2) {
            this.a.a = (LocalDevice)5;
            while (!bd.c(this.a) && this.a.a == 5) {
                block27: {
                    try {
                        streamConnection = bd.a(this.a).acceptAndOpen();
                        if (!bd.c(this.a) && this.a.a == 5) break block27;
                        try {
                            streamConnection.close();
                        }
                        catch (Exception exception) {}
                        bd.c(this.a);
                        return;
                    }
                    catch (Exception exception) {
                        if (!bd.c(this.a)) {
                            String cfr_ignored_7 = "cts acpt ex " + exception;
                            Thread.yield();
                            continue;
                        }
                        break;
                    }
                }
                try {
                    InputStream inputStream = streamConnection.openInputStream();
                    OutputStream outputStream = streamConnection.openOutputStream();
                    this.a.a = new p(bd.a(this.a), inputStream, outputStream);
                }
                catch (Exception exception) {
                    String cfr_ignored_8 = "cts CC ex " + exception;
                    try {
                        streamConnection.close();
                    }
                    catch (Exception exception2) {}
                    Thread.yield();
                    continue;
                }
                bd.a(this.a, streamConnection);
                bd.c(this.a);
                return;
            }
        } else {
            bd.b(this.a);
        }
    }
}

