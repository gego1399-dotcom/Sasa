package A;

import A0.C0076u;
import S0.C0872i;
import android.net.Uri;
import g0.AbstractC3328c;
import h0.C3507s;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: A.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0032a {
    public static int[] _values() {
        return AbstractC3328c.e(5);
    }

    public static float a(float f6, float f10, float f11, float f12) {
        return ((f6 - f10) * f11) + f12;
    }

    public static int b(double d7, int i10, int i11) {
        return (Double.hashCode(d7) + i10) * i11;
    }

    public static int c(float f6, int i10, int i11) {
        return (Float.hashCode(f6) + i10) * i11;
    }

    public static ClassCastException d(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String e(Uri uri, String str) {
        return str + uri;
    }

    public static String f(String str, String str2, boolean z5) {
        return str + z5 + str2;
    }

    public static String g(StringBuilder sb2, float f6, char c2) {
        sb2.append(f6);
        sb2.append(c2);
        return sb2.toString();
    }

    public static String h(StringBuilder sb2, boolean z5, char c2) {
        sb2.append(z5);
        sb2.append(c2);
        return sb2.toString();
    }

    public static ArrayList i(int i10, HashMap hashMap, ArrayList arrayList, int i11, String str) {
        hashMap.put(Integer.valueOf(i10), arrayList);
        ArrayList arrayList2 = new ArrayList(i11);
        arrayList2.add(str);
        return arrayList2;
    }

    public static void j(int i10, int i11, int i12, int i13, int i14) {
        Zl.b.c(i10);
        Zl.b.c(i11);
        Zl.b.c(i12);
        Zl.b.c(i13);
        Zl.b.c(i14);
    }

    public static void k(int i10, C3507s c3507s, int i11, C0872i c0872i) {
        c3507s.g0(Integer.valueOf(i10));
        c3507s.b(Integer.valueOf(i11), c0872i);
    }

    public static void l(long j10, String str, StringBuilder sb2) {
        sb2.append((Object) C0076u.i(j10));
        sb2.append(str);
    }

    public static float m(float f6, float f10, float f11, float f12) {
        return ((f6 * f10) + f11) - f12;
    }

    public static /* synthetic */ String n(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "null" : "REGISTER_ERROR" : "REGISTERED" : "UNREGISTERED" : "NOT_GENERATED" : "ATTEMPT_MIGRATION";
    }

    public static /* synthetic */ String o(int i10) {
        return i10 != 1 ? i10 != 2 ? "null" : "BAD_CONFIG" : "OK";
    }

    public static /* synthetic */ String p(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "null" : "OUT_VARIANCE" : "IN_VARIANCE" : "INVARIANT";
    }

    public static /* synthetic */ String q(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "null" : "TOO_LONG" : "TOO_SHORT_NSN" : "TOO_SHORT_AFTER_IDD" : "NOT_A_NUMBER" : "INVALID_COUNTRY_CODE";
    }

    public static /* synthetic */ String r(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "null" : "AUTH_ERROR" : "BAD_CONFIG" : "OK";
    }

    public static /* synthetic */ String s(int i10) {
        switch (i10) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String t(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE";
    }

    public static /* synthetic */ String u(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "PROPERTY_SETTER" : "PROPERTY_GETTER" : "PROPERTY" : "FUNCTION";
    }
}
