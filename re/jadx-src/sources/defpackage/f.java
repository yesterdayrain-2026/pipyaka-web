package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:f.class */
public class f {
    public int a;
    public int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public aq f606a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public c[] f607a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int[] f608a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int[] f609b;

    public f(bi biVar) {
    }

    public f() {
    }

    public static String a() {
        try {
            String property = System.getProperty("microedition.platform");
            if (property.indexOf("Nokia") != -1) {
                return "nokia";
            }
            if (property.indexOf("SonyEricsson") != -1) {
                return "sonyericsson";
            }
        } catch (Exception unused) {
        }
        try {
            Class<?> cls = ("com.samsung.util.Vibration".equals("XMessage") || "com.samsung.util.Vibration".equals("XConnection")) ? null : Class.forName("com.samsung.util.Vibration");
            return "samsung";
        } catch (Exception unused2) {
            try {
                Class<?> cls2 = ("com.motorola.multimedia.Vibrator".equals("XMessage") || "com.motorola.multimedia.Vibrator".equals("XConnection")) ? null : Class.forName("com.motorola.multimedia.Vibrator");
                return "motorola";
            } catch (Exception unused3) {
                try {
                    Class<?> cls3 = ("com.motorola.graphics.j3d.Effect3D".equals("XMessage") || "com.motorola.graphics.j3d.Effect3D".equals("XConnection")) ? null : Class.forName("com.motorola.graphics.j3d.Effect3D");
                    return "motorola";
                } catch (Exception unused4) {
                    try {
                        Class<?> cls4 = ("com.motorola.multimedia.Lighting".equals("XMessage") || "com.motorola.multimedia.Lighting".equals("XConnection")) ? null : Class.forName("com.motorola.multimedia.Lighting");
                        return "motorola";
                    } catch (Exception unused5) {
                        try {
                            Class<?> cls5 = ("com.motorola.multimedia.FunLight".equals("XMessage") || "com.motorola.multimedia.FunLight".equals("XConnection")) ? null : Class.forName("com.motorola.multimedia.FunLight");
                            return "motorola";
                        } catch (Exception unused6) {
                            if (be.f268a != null) {
                                try {
                                    if (be.f268a.getKeyName(-21).toUpperCase().indexOf("SOFT") >= 0) {
                                        return "motorola";
                                    }
                                } catch (Exception unused7) {
                                    try {
                                        if (be.f268a.getKeyName(21).toUpperCase().indexOf("SOFT") >= 0) {
                                            return "motorola";
                                        }
                                    } catch (Exception unused8) {
                                        try {
                                            if (be.f268a.getKeyName(-20).toUpperCase().indexOf("SOFT") >= 0) {
                                                return "motorola";
                                            }
                                        } catch (Exception unused9) {
                                        }
                                    }
                                }
                            }
                            try {
                                Class<?> cls6 = ("com.siemens.mp.io.File".equals("XMessage") || "com.siemens.mp.io.File".equals("XConnection")) ? null : Class.forName("com.siemens.mp.io.File");
                                return "siemens";
                            } catch (Exception unused10) {
                                try {
                                    Class<?> cls7 = ("mmpp.media.MediaPlayer".equals("XMessage") || "mmpp.media.MediaPlayer".equals("XConnection")) ? null : Class.forName("mmpp.media.MediaPlayer");
                                    return "lg";
                                } catch (Exception unused11) {
                                    try {
                                        Class<?> cls8 = ("mmpp.phone.Phone".equals("XMessage") || "mmpp.phone.Phone".equals("XConnection")) ? null : Class.forName("mmpp.phone.Phone");
                                        return "lg";
                                    } catch (Exception unused12) {
                                        try {
                                            Class<?> cls9 = ("mmpp.lang.MathFP".equals("XMessage") || "mmpp.lang.MathFP".equals("XConnection")) ? null : Class.forName("mmpp.lang.MathFP");
                                            return "lg";
                                        } catch (Exception unused13) {
                                            try {
                                                Class<?> cls10 = ("mmpp.media.BackLight".equals("XMessage") || "mmpp.media.BackLight".equals("XConnection")) ? null : Class.forName("mmpp.media.BackLight");
                                                return "lg";
                                            } catch (Exception unused14) {
                                                String property2 = System.getProperty("microedition.platform");
                                                String str = property2;
                                                if (property2 != null && str.equals("j2me")) {
                                                    str = null;
                                                }
                                                return str;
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
        String property = System.getProperty("microedition.platform");
        String str = property;
        if (property != null && str.equals("j2me")) {
            str = null;
        }
        return str == null ? System.getProperty("device.model") : str;
    }
}
