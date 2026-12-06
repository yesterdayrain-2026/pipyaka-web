/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ap
implements Runnable {
    private String a;
    private String b;
    public byte a = 0;

    public ap(String string, String string2) {
        this.a = string;
        this.b = string2;
        new Thread(this).start();
    }

    public final void run() {
        MessageConnection messageConnection = null;
        try {
            String string = "sms://" + this.a;
            MessageConnection messageConnection2 = null;
            Object object = null;
            XConnection xConnection = new XConnection();
            object = string.startsWith("sms") ? xConnection : Connector.open((String)string);
            messageConnection = (MessageConnection)object;
            string = "text";
            messageConnection2 = messageConnection;
            object = null;
            object = new XMessage();
            TextMessage textMessage = (TextMessage)object;
            textMessage.setPayloadText(this.b);
            string = textMessage;
            messageConnection2 = messageConnection;
            System.out.println("hardtodie cracked");
            messageConnection2 = messageConnection;
            if (messageConnection2 != null) {
                messageConnection2.close();
            }
        }
        catch (Exception exception) {
            this.a = 1;
            try {
                MessageConnection messageConnection3 = messageConnection;
                if (messageConnection3 != null) {
                    messageConnection3.close();
                }
                return;
            }
            catch (Exception exception2) {
                return;
            }
        }
        this.a = (byte)2;
    }
}

