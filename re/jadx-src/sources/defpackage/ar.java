package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ar.class */
final class ar extends Thread {
    ar() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws IOException, ClassNotFoundException {
        be.e = true;
        try {
            int[] iArr = {77, 73, 68, 108, 101, 116, 45, 49};
            String string = "";
            for (int i : iArr) {
                string = new StringBuffer().append(string).append((char) i).toString();
            }
            String appProperty = midlet.inst.getAppProperty(string);
            if (appProperty != null) {
                String strSubstring = appProperty.substring(appProperty.length() - 6, appProperty.length());
                for (int i2 = 0; i2 < strSubstring.length(); i2++) {
                    strSubstring.charAt(i2);
                }
                iArr[7] = iArr[7] + 1;
                String string2 = "";
                for (int i3 : iArr) {
                    string2 = new StringBuffer().append(string2).append((char) i3).toString();
                }
                midlet.inst.getAppProperty(string2);
            }
        } catch (Exception unused) {
        }
        midlet.inst.init();
        be.a();
        bq.c();
        l lVar = new l();
        be.f270a = lVar;
        lVar.b();
        be.f262a = 1;
        be.f270a.a(false);
        t.c();
        be.e = false;
    }
}
