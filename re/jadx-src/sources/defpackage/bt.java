package defpackage;

import java.io.DataInputStream;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bt.class */
public final class bt {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f575a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static String[] f577b;
    private static String[] c;
    private static char a = "|".charAt(0);
    private static char b = ";".charAt(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f576a = -2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String[] f578a = null;

    public static void a() {
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(midlet.inst.getClass().getResourceAsStream("/lang.txt"));
            dataInputStream = dataInputStream2;
            byte[] bArr = new byte[dataInputStream2.available()];
            dataInputStream.read(bArr);
            String[] strArrA = m.a(new String(bArr, "UTF-8"), a);
            c = strArrA;
            f578a = m.a(strArrA[0], b);
            try {
                dataInputStream.close();
            } catch (Exception unused) {
            }
            int i = 0;
            try {
                int i2 = Integer.parseInt(midlet.inst.getAppProperty("Language"));
                for (int i3 = 0; i3 < f578a.length; i3 += 3) {
                    if (i2 == Integer.parseInt(f578a[i3 + 1])) {
                        a(i);
                        return;
                    }
                    i++;
                }
            } catch (Exception e) {
                new StringBuffer().append("no def lang ").append(e).toString();
            }
            if (be.Q != -1) {
                int i4 = 0;
                for (int i5 = 0; i5 < f578a.length; i5 += 3) {
                    try {
                        if (be.Q == Integer.parseInt(f578a[i5 + 1])) {
                            a(i4);
                            return;
                        }
                        i4++;
                    } catch (Exception e2) {
                        new StringBuffer().append("no start lang ").append(e2).toString();
                        return;
                    }
                }
            }
        } catch (Exception e3) {
            new StringBuffer().append("load lang err ").append(e3).toString();
            c = null;
            f578a = null;
            b();
            try {
                dataInputStream.close();
            } catch (Exception unused2) {
            }
        }
    }

    public static void a(int i) {
        try {
            f576a = Integer.parseInt(f578a[(i * 3) + 1]);
            f575a = Integer.parseInt(f578a[(i * 3) + 2]) != 0;
            f577b = m.a(c[i + 1], b);
        } catch (Exception e) {
            new StringBuffer().append("set lang err ").append(e).toString();
            b();
        }
        c = null;
        f578a = null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m118a(int i) {
        return f577b != null ? f577b[i] : "";
    }

    public static String b(int i) {
        return f577b != null ? f577b[i + 64] : "";
    }

    public static void b() {
        f576a = -1;
        f575a = false;
        f577b = m.a("_;Play;_;Multiplayer;Start!;Join game;_;_;_;Settings;Music;Vibra;Controls;Update;Purchase;About;Quit;Level;Graphics;_;_;_;_;_;SFX;Erase career;Create game;# bots;Map;_;Friendly fire;Resume;Quit game;Nickname;_;Help;_;Tips;Misc;_;_;_;_;Weather;_;_;_;Blood;_;_;_;_;_;_;_;Invite friend;Server stuff;Bots level;Team;_;SFX detail;_;_;_;Deathmatch;Teamplay;CTF;Balance: On;Balance: Off;Bots vs Humans;On;Off;Low;Medium;High;Highest;Blue;Red;Random;Waiting for clients...;Connected:;Searching devices...;If game runs slowly, try to change graphics/sound settings;Press # during the game to change weapon;To continue playing, please buy full version of the game;Level completed!;To be continued...;Oops! Try again...;Quit to menu?;To register you should send sms with text;on number;Price of the sms:;Message was successfully sent!;Send sms;Enter code;Thank you for registration!;Invalid key! Please, try again.;Waiting for answer...;Check your inbox and enter code here.;To get;melons, SMS will be sent. ;Delete current career?;Cool java-game, Pipyaki: ;|", ";".charAt(0));
        c = null;
        f578a = null;
    }
}
