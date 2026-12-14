package A;

import C2.AbstractC0209b;
import java.util.HashMap;
import java.util.List;
import z2.C5387m;

/* loaded from: classes.dex */
public abstract /* synthetic */ class B {
    public static void A(C5387m c5387m, k3.F f6) {
        f6.b(new androidx.media3.common.b(c5387m));
    }

    public static String B(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static /* synthetic */ String C(int i10) {
        if (i10 == 1) {
            return "surface";
        }
        if (i10 == 2) {
            return "texture";
        }
        if (i10 == 3) {
            return "image";
        }
        throw null;
    }

    public static /* synthetic */ String D(int i10) {
        if (i10 == 1) {
            return "opaque";
        }
        if (i10 == 2) {
            return "transparent";
        }
        throw null;
    }

    public static /* synthetic */ String E(int i10) {
        switch (i10) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static int a(String str) {
        return str != null ? 4 : 1;
    }

    public static int b(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("surface")) {
            return 1;
        }
        if (str.equals("texture")) {
            return 2;
        }
        if (str.equals("image")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.RenderMode.".concat(str));
    }

    public static int c(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("opaque")) {
            return 1;
        }
        if (str.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.TransparencyMode.".concat(str));
    }

    public static /* synthetic */ int d(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    if (i10 == 4) {
                        return 4;
                    }
                    throw null;
                }
            }
        }
        return i11;
    }

    public static int e(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    public static int f(int i10, int i11, long j10) {
        return (Long.hashCode(j10) + i10) * i11;
    }

    public static int g(int i10, int i11, List list) {
        return (list.hashCode() + i10) * i11;
    }

    public static int h(int i10, int i11, boolean z5) {
        return (Boolean.hashCode(z5) + i10) * i11;
    }

    public static String i(int i10, int i11, String str) {
        return str.substring(i11, str.length() - i10);
    }

    public static String j(int i10, String str, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    public static String k(long j10, String str) {
        return str + j10;
    }

    public static String l(String str, long j10, String str2) {
        return str + j10 + str2;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String n(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String o(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String p(StringBuilder sb2, String str) {
        return str + ((Object) sb2);
    }

    public static String q(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String r(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static void s(int i10, String str, String str2) {
        AbstractC0209b.g(str2, str + i10);
    }

    public static void t(int i10, HashMap hashMap, String str, int i11, String str2) {
        hashMap.put(str, Integer.valueOf(i10));
        hashMap.put(str2, Integer.valueOf(i11));
    }

    public static /* synthetic */ void u(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void v(String str, String str2, String str3) {
        AbstractC0209b.g(str3, str + str2);
    }

    public static void w(StringBuilder sb2, int i10, String str, int i11, String str2) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
    }

    public static void x(StringBuilder sb2, String str, int i10, String str2, int i11) {
        sb2.append(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
    }

    public static void y(StringBuilder sb2, String str, long j10, String str2) {
        sb2.append(str);
        sb2.append(j10);
        sb2.append(str2);
    }

    public static void z(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }
}
