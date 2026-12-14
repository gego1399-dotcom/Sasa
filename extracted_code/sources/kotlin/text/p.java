package kotlin.text;

import Rh.C;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.I;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class p extends o {
    public static String a1(char[] cArr, int i10, int i11) {
        kotlin.collections.o.c(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    public static String b1(byte[] bArr) {
        Intrinsics.d(bArr, "<this>");
        return new String(bArr, a.f50919a);
    }

    public static byte[] c1(String str) {
        Intrinsics.d(str, "<this>");
        byte[] bytes = str.getBytes(a.f50919a);
        Intrinsics.c(bytes, "getBytes(...)");
        return bytes;
    }

    public static boolean d1(String str, String suffix, boolean z5) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(suffix, "suffix");
        return !z5 ? str.endsWith(suffix) : h1(str.length() - suffix.length(), 0, suffix.length(), str, suffix, true);
    }

    public static boolean e1(String str, String str2, boolean z5) {
        return str == null ? str2 == null : !z5 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean f1(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.p.f1(java.lang.String):boolean");
    }

    public static final void g1(String str) {
        throw new NumberFormatException(C.i('\'', "Invalid number format: '", str));
    }

    public static boolean h1(int i10, int i11, int i12, String str, String other, boolean z5) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(other, "other");
        return !z5 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z5, i10, other, i11, i12);
    }

    public static String i1(int i10, String str) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char charAt = str.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = charAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append((CharSequence) str);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNull(sb3);
        return sb3;
    }

    public static String j1(String str, char c2, char c4) {
        Intrinsics.d(str, "<this>");
        String replace = str.replace(c2, c4);
        Intrinsics.c(replace, "replace(...)");
        return replace;
    }

    public static String k1(String str, String oldValue, String newValue) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(oldValue, "oldValue");
        Intrinsics.d(newValue, "newValue");
        int q12 = StringsKt__StringsKt.q1(str, oldValue, 0, false);
        if (q12 < 0) {
            return str;
        }
        int length = oldValue.length();
        int i10 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i11 = 0;
        do {
            sb2.append((CharSequence) str, i11, q12);
            sb2.append(newValue);
            i11 = q12 + length;
            if (q12 >= str.length()) {
                break;
            }
            q12 = StringsKt__StringsKt.q1(str, oldValue, q12 + i10, false);
        } while (q12 > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    public static boolean l1(String str, int i10, String str2, boolean z5) {
        Intrinsics.d(str, "<this>");
        return !z5 ? str.startsWith(str2, i10) : h1(i10, 0, str2.length(), str, str2, z5);
    }

    public static boolean m1(String str, String prefix, boolean z5) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(prefix, "prefix");
        return !z5 ? str.startsWith(prefix) : h1(0, 0, prefix.length(), str, prefix, z5);
    }

    public static Double n1(String str) {
        Intrinsics.d(str, "<this>");
        try {
            if (f1(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Integer o1(String str) {
        boolean z5;
        int i10;
        int i11;
        Intrinsics.d(str, "<this>");
        I.P(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char charAt = str.charAt(0);
        int i13 = -2147483647;
        if (Intrinsics.e(charAt, 48) < 0) {
            i10 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z5 = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i13 = LinearLayoutManager.INVALID_OFFSET;
                z5 = true;
            }
        } else {
            z5 = false;
            i10 = 0;
        }
        int i14 = -59652323;
        while (i10 < length) {
            int digit = Character.digit((int) str.charAt(i10), 10);
            if (digit < 0) {
                return null;
            }
            if ((i12 < i14 && (i14 != -59652323 || i12 < (i14 = i13 / 10))) || (i11 = i12 * 10) < i13 + digit) {
                return null;
            }
            i12 = i11 - digit;
            i10++;
        }
        return z5 ? Integer.valueOf(i12) : Integer.valueOf(-i12);
    }

    public static Long p1(String str) {
        boolean z5;
        Intrinsics.d(str, "<this>");
        I.P(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char charAt = str.charAt(0);
        long j10 = -9223372036854775807L;
        if (Intrinsics.e(charAt, 48) < 0) {
            z5 = true;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z5 = false;
                i10 = 1;
            } else {
                if (charAt != '-') {
                    return null;
                }
                j10 = Long.MIN_VALUE;
                i10 = 1;
            }
        } else {
            z5 = false;
        }
        long j11 = 0;
        long j12 = -256204778801521550L;
        while (i10 < length) {
            int digit = Character.digit((int) str.charAt(i10), 10);
            if (digit < 0) {
                return null;
            }
            if (j11 < j12) {
                if (j12 != -256204778801521550L) {
                    return null;
                }
                j12 = j10 / 10;
                if (j11 < j12) {
                    return null;
                }
            }
            long j13 = j11 * 10;
            long j14 = digit;
            if (j13 < j10 + j14) {
                return null;
            }
            j11 = j13 - j14;
            i10++;
        }
        return z5 ? Long.valueOf(j11) : Long.valueOf(-j11);
    }
}
