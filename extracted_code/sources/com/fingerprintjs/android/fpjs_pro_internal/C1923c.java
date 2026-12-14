package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1923c {

    /* renamed from: c, reason: collision with root package name */
    public static int f27967c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27968d = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f27969a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27970b;

    public C1923c(String str, String str2) {
        this.f27969a = str;
        this.f27970b = str2;
    }

    public static /* synthetic */ Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16;
        int i17 = ~(i14 | i10);
        int i18 = ~i14;
        int i19 = ~i10;
        int i20 = i18 | i19;
        int i21 = i17 | (~(i20 | i12));
        int i22 = i19 | i14;
        int i23 = (~i20) | i12;
        int i24 = ((-1456209920) * i15) + (1500774400 * i13) + ((-665583616) * i11) + (914001539 * i23) + (i22 * 914001539) + ((-914001539) * i21) + ((-1579585154) * i14) + (i12 * (-1579585154)) + 1163788288;
        int j10 = Re.j.j(i15, 1302866265, ((-1587644119) * i13) + i12 + i14 + i11);
        if (Re.j.k(j10, 74579968, (i15 * 593082711) + (i13 * (-1467678585)) + (i11 * (-855313873)) + (i23 * 13) + (i22 * 13) + (i21 * (-13)) + (i14 * (-855313886)) + ((i12 * (-855313886)) - 1253577507), -1668153344, ((-2144468992) * j10) + i24) == 1) {
            C1923c c1923c = (C1923c) objArr[0];
            int i25 = f27968d + 25;
            f27967c = i25 % 128;
            if (i25 % 2 != 0) {
                int hashCode = c1923c.f27969a.hashCode();
                i16 = (((hashCode | (-13)) << 1) - (hashCode ^ (-13))) / c1923c.f27970b.hashCode();
            } else {
                int hashCode2 = c1923c.f27969a.hashCode() * 31;
                int hashCode3 = c1923c.f27970b.hashCode();
                i16 = (hashCode2 & hashCode3) + (hashCode3 | hashCode2);
            }
            return Integer.valueOf(i16);
        }
        C1923c c1923c2 = (C1923c) objArr[0];
        Object obj = objArr[1];
        int i26 = f27967c;
        int i27 = (i26 + 17) % 128;
        f27968d = i27;
        if (c1923c2 == obj) {
            int i28 = (i27 & 59) + (i27 | 59);
            f27967c = i28 % 128;
            return i28 % 2 != 0 ? Boolean.TRUE : Boolean.TRUE;
        }
        if (obj instanceof C1923c) {
            C1923c c1923c3 = (C1923c) obj;
            if (!Intrinsics.areEqual(c1923c2.f27969a, c1923c3.f27969a)) {
                int i29 = (f27967c + 69) % 128;
                f27968d = i29;
                int i30 = ((i29 | 93) << 1) - (i29 ^ 93);
                f27967c = i30 % 128;
                if (i30 % 2 == 0) {
                    return Boolean.FALSE;
                }
                throw null;
            }
            if (Intrinsics.areEqual(c1923c2.f27970b, c1923c3.f27970b)) {
                return Boolean.TRUE;
            }
            int i31 = f27968d;
            f27967c = ((i31 & 81) + (i31 | 81)) % 128;
        } else {
            f27968d = (((i26 | 119) << 1) - (i26 ^ 119)) % 128;
        }
        return Boolean.FALSE;
    }

    public final boolean equals(Object obj) {
        return ((Boolean) a(new Object[]{this, obj}, AbstractC1940f1.f(), AbstractC1940f1.f(), -544107344, AbstractC1940f1.f(), 544107344, AbstractC1940f1.f())).booleanValue();
    }

    public final int hashCode() {
        return ((Integer) a(new Object[]{this}, AbstractC1940f1.f(), AbstractC1940f1.f(), 504699682, AbstractC1940f1.f(), -504699681, AbstractC1940f1.f())).intValue();
    }

    public final String toString() {
        String o3;
        int i10 = f27968d;
        int i11 = ((i10 | 1) << 1) - (i10 ^ 1);
        f27967c = i11 % 128;
        int i12 = i11 % 2;
        String str = this.f27970b;
        String str2 = this.f27969a;
        if (i12 != 0) {
            o3 = A.B.o("InputDeviceData(name=", str2, ", vendor=", str, ")");
            int i13 = 15 / 0;
        } else {
            o3 = A.B.o("InputDeviceData(name=", str2, ", vendor=", str, ")");
        }
        f27968d = (f27967c + 25) % 128;
        return o3;
    }
}
