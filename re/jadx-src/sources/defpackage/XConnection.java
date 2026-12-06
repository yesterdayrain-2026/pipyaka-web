package defpackage;

import java.io.IOException;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.MessageListener;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:XConnection.class */
public class XConnection implements MessageConnection {
    public void close() throws IOException {
    }

    public Message newMessage(String s) {
        return null;
    }

    public Message newMessage(String s, String s1) {
        return null;
    }

    public int numberOfSegments(Message message) {
        return 0;
    }

    public Message receive() throws IOException {
        return null;
    }

    public void send(Message message1) throws IOException {
    }

    public void setMessageListener(MessageListener messagelistener1) throws IOException {
    }

    public String toString() {
        return "javax.wireless.messaging.MessageConnection";
    }
}
