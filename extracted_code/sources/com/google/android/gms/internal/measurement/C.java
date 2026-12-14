package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class C extends RuntimeException {
    public static C a(int i10, String str, int i11, String str2) {
        return new C(e(i10, str, i11, str2));
    }

    public static C b(int i10, String str, String str2) {
        return new C(e(i10, str, i10 + 1, str2));
    }

    public static C c(int i10, String str, String str2) {
        return new C(e(i10, str, -1, str2));
    }

    public static C d(String str) {
        return new C(str);
    }

    public static String e(int i10, String str, int i11, String str2) {
        if (i11 < 0) {
            i11 = str2.length();
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(": ");
        if (i10 > 8) {
            sb2.append("...");
            sb2.append((CharSequence) str2, i10 - 5, i10);
        } else {
            sb2.append((CharSequence) str2, 0, i10);
        }
        sb2.append('[');
        sb2.append(str2.substring(i10, i11));
        sb2.append(']');
        if (str2.length() - i11 > 8) {
            sb2.append((CharSequence) str2, i11, i11 + 5);
            sb2.append("...");
        } else {
            sb2.append((CharSequence) str2, i11, str2.length());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
