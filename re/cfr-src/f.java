/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class f {
    public int a;
    public int b;
    public aq a;
    public c[] a;
    public int[] a;
    public int[] b;

    public f(bi bi2) {
    }

    public f() {
    }

    public static String a() {
        String string;
        try {
            string = System.getProperty("microedition.platform");
            if (string.indexOf("Nokia") != -1) {
                return "nokia";
            }
            if (string.indexOf("SonyEricsson") != -1) {
                return "sonyericsson";
            }
        }
        catch (Exception exception) {}
        try {
            String string2 = "com.samsung.util.Vibration";
            Object var1_11 = null;
            Class<?> clazz = null;
            clazz = string2.equals("XMessage") || string2.equals("XConnection") ? null : Class.forName(string2);
            return "samsung";
        }
        catch (Exception exception) {
            try {
                String string3 = "com.motorola.multimedia.Vibrator";
                Object var1_12 = null;
                Class<?> clazz = null;
                clazz = string3.equals("XMessage") || string3.equals("XConnection") ? null : Class.forName(string3);
                return "motorola";
            }
            catch (Exception exception2) {
                try {
                    String string4 = "com.motorola.graphics.j3d.Effect3D";
                    Object var1_13 = null;
                    Class<?> clazz = null;
                    clazz = string4.equals("XMessage") || string4.equals("XConnection") ? null : Class.forName(string4);
                    return "motorola";
                }
                catch (Exception exception3) {
                    try {
                        String string5 = "com.motorola.multimedia.Lighting";
                        Object var1_14 = null;
                        Class<?> clazz = null;
                        clazz = string5.equals("XMessage") || string5.equals("XConnection") ? null : Class.forName(string5);
                        return "motorola";
                    }
                    catch (Exception exception4) {
                        try {
                            String string6 = "com.motorola.multimedia.FunLight";
                            Object var1_15 = null;
                            Class<?> clazz = null;
                            clazz = string6.equals("XMessage") || string6.equals("XConnection") ? null : Class.forName(string6);
                            return "motorola";
                        }
                        catch (Exception exception5) {
                            if (be.a != null) {
                                try {
                                    if (be.a.getKeyName(-21).toUpperCase().indexOf("SOFT") >= 0) {
                                        return "motorola";
                                    }
                                }
                                catch (Exception exception6) {
                                    try {
                                        if (be.a.getKeyName(21).toUpperCase().indexOf("SOFT") >= 0) {
                                            return "motorola";
                                        }
                                    }
                                    catch (Exception exception7) {
                                        try {
                                            if (be.a.getKeyName(-20).toUpperCase().indexOf("SOFT") >= 0) {
                                                return "motorola";
                                            }
                                        }
                                        catch (Exception exception8) {}
                                    }
                                }
                            }
                            try {
                                String string7 = "com.siemens.mp.io.File";
                                Object var1_16 = null;
                                Class<?> clazz = null;
                                clazz = string7.equals("XMessage") || string7.equals("XConnection") ? null : Class.forName(string7);
                                return "siemens";
                            }
                            catch (Exception exception9) {
                                try {
                                    String string8 = "mmpp.media.MediaPlayer";
                                    Object var1_17 = null;
                                    Class<?> clazz = null;
                                    clazz = string8.equals("XMessage") || string8.equals("XConnection") ? null : Class.forName(string8);
                                    return "lg";
                                }
                                catch (Exception exception10) {
                                    try {
                                        String string9 = "mmpp.phone.Phone";
                                        Object var1_18 = null;
                                        Class<?> clazz = null;
                                        clazz = string9.equals("XMessage") || string9.equals("XConnection") ? null : Class.forName(string9);
                                        return "lg";
                                    }
                                    catch (Exception exception11) {
                                        try {
                                            String string10 = "mmpp.lang.MathFP";
                                            Object var1_19 = null;
                                            Class<?> clazz = null;
                                            clazz = string10.equals("XMessage") || string10.equals("XConnection") ? null : Class.forName(string10);
                                            return "lg";
                                        }
                                        catch (Exception exception12) {
                                            try {
                                                String string11 = "mmpp.media.BackLight";
                                                Object var1_20 = null;
                                                Class<?> clazz = null;
                                                clazz = string11.equals("XMessage") || string11.equals("XConnection") ? null : Class.forName(string11);
                                                return "lg";
                                            }
                                            catch (Exception exception13) {
                                                string = System.getProperty("microedition.platform");
                                                if (string != null && string.equals("j2me")) {
                                                    string = null;
                                                }
                                                return string;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static String b() {
        String string = System.getProperty("microedition.platform");
        if (string != null && string.equals("j2me")) {
            string = null;
        }
        String string2 = System.getProperty("device.model");
        string = string == null ? string2 : string;
        return string;
    }
}

