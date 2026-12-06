/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bt {
    private static char a = "|".charAt(0);
    private static char b = ";".charAt(0);
    public static boolean a;
    public static int a;
    private static String[] b;
    private static String[] c;
    public static String[] a;

    public static void a() {
        DataInputStream dataInputStream = null;
        try {
            dataInputStream = new DataInputStream(((Object)((Object)midlet.inst)).getClass().getResourceAsStream("/lang.txt"));
            byte[] byArray = new byte[dataInputStream.available()];
            dataInputStream.read(byArray);
            c = m.a(new String(byArray, "UTF-8"), a);
            a = m.a(c[0], b);
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "load lang err " + exception;
            c = null;
            a = null;
            bt.b();
            try {
                dataInputStream.close();
                return;
            }
            catch (Exception exception2) {
                return;
            }
        }
        try {
            dataInputStream.close();
        }
        catch (Exception exception) {}
        int n2 = 0;
        try {
            int n3 = Integer.parseInt(midlet.inst.getAppProperty("Language"));
            for (int i2 = 0; i2 < a.length; i2 += 3) {
                if (n3 == Integer.parseInt(a[i2 + 1])) {
                    bt.a(n2);
                    return;
                }
                ++n2;
            }
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "no def lang " + exception;
        }
        if (be.Q != -1) {
            try {
                n2 = 0;
                for (int i3 = 0; i3 < a.length; i3 += 3) {
                    if (be.Q == Integer.parseInt(a[i3 + 1])) {
                        bt.a(n2);
                        return;
                    }
                    ++n2;
                }
                return;
            }
            catch (Exception exception) {
                String cfr_ignored_2 = "no start lang " + exception;
            }
        }
    }

    public static void a(int n2) {
        try {
            a = Integer.parseInt(a[n2 * 3 + 1]);
            a = Integer.parseInt(a[n2 * 3 + 2]) != 0;
            b = m.a(c[n2 + 1], b);
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "set lang err " + exception;
            bt.b();
        }
        c = null;
        a = null;
    }

    public static String a(int n2) {
        if (b != null) {
            return b[n2];
        }
        return "";
    }

    public static String b(int n2) {
        if (b != null) {
            return b[n2 + 64];
        }
        return "";
    }

    public static void b() {
        String string = "_;Play;_;Multiplayer;Start!;Join game;_;_;_;Settings;Music;Vibra;Controls;Update;Purchase;About;Quit;Level;Graphics;_;_;_;_;_;SFX;Erase career;Create game;# bots;Map;_;Friendly fire;Resume;Quit game;Nickname;_;Help;_;Tips;Misc;_;_;_;_;Weather;_;_;_;Blood;_;_;_;_;_;_;_;Invite friend;Server stuff;Bots level;Team;_;SFX detail;_;_;_;Deathmatch;Teamplay;CTF;Balance: On;Balance: Off;Bots vs Humans;On;Off;Low;Medium;High;Highest;Blue;Red;Random;Waiting for clients...;Connected:;Searching devices...;If game runs slowly, try to change graphics/sound settings;Press # during the game to change weapon;To continue playing, please buy full version of the game;Level completed!;To be continued...;Oops! Try again...;Quit to menu?;To register you should send sms with text;on number;Price of the sms:;Message was successfully sent!;Send sms;Enter code;Thank you for registration!;Invalid key! Please, try again.;Waiting for answer...;Check your inbox and enter code here.;To get;melons, SMS will be sent. ;Delete current career?;Cool java-game, Pipyaki: ;|";
        a = -1;
        a = false;
        b = m.a(string, ";".charAt(0));
        c = null;
        a = null;
    }

    static {
        a = -2;
        a = null;
    }
}

