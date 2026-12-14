package Gl;

import Vl.C1019j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: Gl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0405b {

    /* renamed from: a, reason: collision with root package name */
    public static final C0405b f5893a = new C0405b();

    /* renamed from: b, reason: collision with root package name */
    public static final C0405b f5894b = new C0405b();

    /* renamed from: c, reason: collision with root package name */
    public static final C0405b f5895c = new C0405b();

    public static final C0412i a(C0405b c0405b, String str) {
        C0412i c0412i = new C0412i(str);
        C0412i.f5918d.put(str, c0412i);
        return c0412i;
    }

    public static String b(String str, int i10, int i11, int i12, String str2) {
        int i13 = (i12 & 1) != 0 ? 0 : i10;
        int length = (i12 & 2) != 0 ? str.length() : i11;
        boolean z5 = (i12 & 8) == 0;
        boolean z6 = (i12 & 16) == 0;
        boolean z10 = (i12 & 32) == 0;
        boolean z11 = (i12 & 64) == 0;
        Intrinsics.d(str, "<this>");
        int i14 = i13;
        while (i14 < length) {
            int codePointAt = str.codePointAt(i14);
            int i15 = 128;
            int i16 = 32;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z11) || StringsKt.x1(str2, (char) codePointAt) || ((codePointAt == 37 && (!z5 || (z6 && !d(i14, length, str)))) || (codePointAt == 43 && z10)))) {
                C1019j c1019j = new C1019j();
                c1019j.g0(i13, i14, str);
                C1019j c1019j2 = null;
                while (i14 < length) {
                    int codePointAt2 = str.codePointAt(i14);
                    if (!z5 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z10) {
                            c1019j.i0(z5 ? "+" : "%2B");
                        } else if (codePointAt2 < i16 || codePointAt2 == 127 || ((codePointAt2 >= i15 && !z11) || StringsKt.x1(str2, (char) codePointAt2) || (codePointAt2 == 37 && (!z5 || (z6 && !d(i14, length, str)))))) {
                            if (c1019j2 == null) {
                                c1019j2 = new C1019j();
                            }
                            c1019j2.j0(codePointAt2);
                            while (!c1019j2.n1()) {
                                byte readByte = c1019j2.readByte();
                                c1019j.v(37);
                                char[] cArr = t.f5980k;
                                c1019j.v(cArr[((readByte & 255) >> 4) & 15]);
                                c1019j.v(cArr[readByte & 15]);
                            }
                        } else {
                            c1019j.j0(codePointAt2);
                        }
                    }
                    i14 += Character.charCount(codePointAt2);
                    i15 = 128;
                    i16 = 32;
                }
                return c1019j.m();
            }
            i14 += Character.charCount(codePointAt);
        }
        String substring = str.substring(i13, length);
        Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static boolean d(int i10, int i11, String str) {
        int i12 = i10 + 2;
        return i12 < i11 && str.charAt(i10) == '%' && Hl.b.r(str.charAt(i10 + 1)) != -1 && Hl.b.r(str.charAt(i12)) != -1;
    }

    public static String e(int i10, int i11, int i12, String str) {
        int i13;
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        boolean z5 = (i12 & 4) == 0;
        Intrinsics.d(str, "<this>");
        int i14 = i10;
        while (i14 < i11) {
            char charAt = str.charAt(i14);
            if (charAt == '%' || (charAt == '+' && z5)) {
                C1019j c1019j = new C1019j();
                c1019j.g0(i10, i14, str);
                while (i14 < i11) {
                    int codePointAt = str.codePointAt(i14);
                    if (codePointAt != 37 || (i13 = i14 + 2) >= i11) {
                        if (codePointAt == 43 && z5) {
                            c1019j.v(32);
                            i14++;
                        }
                        c1019j.j0(codePointAt);
                        i14 += Character.charCount(codePointAt);
                    } else {
                        int r5 = Hl.b.r(str.charAt(i14 + 1));
                        int r6 = Hl.b.r(str.charAt(i13));
                        if (r5 != -1 && r6 != -1) {
                            c1019j.v((r5 << 4) + r6);
                            i14 = Character.charCount(codePointAt) + i13;
                        }
                        c1019j.j0(codePointAt);
                        i14 += Character.charCount(codePointAt);
                    }
                }
                return c1019j.m();
            }
            i14++;
        }
        String substring = str.substring(i10, i11);
        Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static ArrayList f(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 <= str.length()) {
            int D12 = StringsKt.D1(str, '&', i10, 4);
            if (D12 == -1) {
                D12 = str.length();
            }
            int D13 = StringsKt.D1(str, '=', i10, 4);
            if (D13 == -1 || D13 > D12) {
                String substring = str.substring(i10, D12);
                Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring);
                arrayList.add(null);
            } else {
                String substring2 = str.substring(i10, D13);
                Intrinsics.c(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring2);
                String substring3 = str.substring(D13 + 1, D12);
                Intrinsics.c(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring3);
            }
            i10 = D12 + 1;
        }
        return arrayList;
    }

    public static void g(StringBuilder sb2, List list) {
        Intrinsics.d(list, "<this>");
        Qj.e N12 = androidx.room.I.N1(2, androidx.room.I.U1(0, list.size()));
        int i10 = N12.f12957a;
        int i11 = N12.f12958b;
        int i12 = N12.f12959c;
        if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i10);
            String str2 = (String) list.get(i10 + 1);
            if (i10 > 0) {
                sb2.append('&');
            }
            sb2.append(str);
            if (str2 != null) {
                sb2.append('=');
                sb2.append(str2);
            }
            if (i10 == i11) {
                return;
            } else {
                i10 += i12;
            }
        }
    }

    public synchronized C0412i c(String javaName) {
        C0412i c0412i;
        String str;
        try {
            Intrinsics.d(javaName, "javaName");
            LinkedHashMap linkedHashMap = C0412i.f5918d;
            c0412i = (C0412i) linkedHashMap.get(javaName);
            if (c0412i == null) {
                if (kotlin.text.p.m1(javaName, "TLS_", false)) {
                    String substring = javaName.substring(4);
                    Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
                    str = "SSL_".concat(substring);
                } else if (kotlin.text.p.m1(javaName, "SSL_", false)) {
                    String substring2 = javaName.substring(4);
                    Intrinsics.c(substring2, "this as java.lang.String).substring(startIndex)");
                    str = "TLS_".concat(substring2);
                } else {
                    str = javaName;
                }
                c0412i = (C0412i) linkedHashMap.get(str);
                if (c0412i == null) {
                    c0412i = new C0412i(javaName);
                }
                linkedHashMap.put(javaName, c0412i);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c0412i;
    }
}
