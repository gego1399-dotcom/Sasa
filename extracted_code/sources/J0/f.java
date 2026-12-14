package j0;

import C2.P;
import java.util.ArrayList;
import sd.AbstractC4800a;

/* loaded from: classes.dex */
public abstract /* synthetic */ class f {
    public static final boolean a(int i10) {
        return !AbstractC4800a.a();
    }

    public static final boolean b(int i10) {
        Boolean bool;
        if (AbstractC4800a.a()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                AbstractC4800a.f54871a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static int c(int i10, int i11, int i12, int i13) {
        return (i10 * i11) + i12 + i13;
    }

    public static Object d(int i10, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i10);
    }

    public static String e(int i10, int i11, String str, String str2, String str3) {
        return str + i10 + str2 + i11 + str3;
    }

    public static String f(int i10, String str) {
        return str + i10;
    }

    public static String g(int i10, String str, int i11, String str2) {
        return str + i10 + str2 + i11;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(StringBuilder sb2, int i10, char c2) {
        sb2.append(i10);
        sb2.append(c2);
        return sb2.toString();
    }

    public static StringBuilder k(int i10, int i11, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder l(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder m(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    public static StringBuilder n(String str, long j10, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder o(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder p(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static void q(int i10, int i11, int i12, int i13, int i14) {
        P.L(i10);
        P.L(i11);
        P.L(i12);
        P.L(i13);
        P.L(i14);
    }
}
