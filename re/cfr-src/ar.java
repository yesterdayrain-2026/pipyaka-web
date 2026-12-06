/*
 * Decompiled with CFR 0.152.
 */
final class ar
extends Thread {
    ar() {
    }

    public final void run() {
        be.e = true;
        try {
            int n2;
            int[] nArray = new int[]{77, 73, 68, 108, 101, 116, 45, 49};
            String string = "";
            for (n2 = 0; n2 < nArray.length; ++n2) {
                string = string + (char)nArray[n2];
            }
            if ((string = midlet.inst.getAppProperty(string)) != null) {
                string = string.substring(string.length() - 6, string.length());
                for (n2 = 0; n2 < string.length(); ++n2) {
                    string.charAt(n2);
                }
                nArray[7] = nArray[7] + 1;
                string = "";
                for (n2 = 0; n2 < nArray.length; ++n2) {
                    string = string + (char)nArray[n2];
                }
                midlet.inst.getAppProperty(string);
            }
        }
        catch (Exception exception) {}
        midlet.inst.init();
        be.a();
        bq.c();
        be.a = new l();
        be.a.b();
        be.a = 1;
        be.a.a(false);
        t.c();
        be.e = false;
    }
}

