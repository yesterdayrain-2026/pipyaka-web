package defpackage;

import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ap.class */
public final class ap implements Runnable {
    private String a;
    private String b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f51a = 0;

    public ap(String str, String str2) {
        this.a = str;
        this.b = str2;
        new Thread(this).start();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Connection connection = null;
        try {
            String string = new StringBuffer().append("sms://").append(this.a).toString();
            connection = (MessageConnection) (string.startsWith("sms") ? new XConnection() : Connector.open(string));
            new XMessage().setPayloadText(this.b);
            System.out.println("hardtodie cracked");
            if (connection != null) {
                connection.close();
            }
            this.f51a = (byte) 2;
        } catch (Exception unused) {
            this.f51a = (byte) 1;
            Connection connection2 = connection;
            if (connection2 != null) {
                try {
                    connection2.close();
                } catch (Exception unused2) {
                }
            }
        }
    }
}
