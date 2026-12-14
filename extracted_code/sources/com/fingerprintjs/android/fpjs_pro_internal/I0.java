package com.fingerprintjs.android.fpjs_pro_internal;

import com.google.android.gms.location.LocationRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class I0 {

    /* renamed from: c, reason: collision with root package name */
    public static int f27188c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27189d = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f27190a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27191b;

    public I0(String str, String str2) {
        this.f27190a = str;
        this.f27191b = str2;
    }

    public static /* synthetic */ Object b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int hashCode;
        int i16 = ~i11;
        int i17 = ~i15;
        int i18 = ~(i16 | i17 | i14);
        int i19 = ~i14;
        int i20 = i18 | (~(i16 | i19 | i15));
        int i21 = (~(i14 | i17)) | i16 | (~(i19 | i15));
        int i22 = 1305971684 * i21;
        int i23 = (892338176 * i12) + ((-1446510592) * i13) + ((-89653248) * i10) + i22 + ((-1305971684) * i17) + (i20 * (-1305971684)) + ((-1395624931) * i15) + ((1216318437 * i11) - 781189120);
        int j10 = Re.j.j(i12, -1897213938, (1112421973 * i13) + i11 + i15 + i10);
        if (Re.j.k(j10, 563281920, (i12 * 856652822) + (i13 * (-1378896031)) + (i10 * 2010091741) + (i21 * 980) + (i17 * (-980)) + (i20 * (-980)) + (i15 * 2010090761) + (i11 * 2010092721) + 1217064380, -1077346304, ((-1657864192) * j10) + i23) == 1) {
            int i24 = f27189d;
            int i25 = (i24 & 65) + (i24 | 65);
            f27188c = i25 % 128;
            if (i25 % 2 == 0) {
                return "";
            }
            throw null;
        }
        I0 i02 = (I0) objArr[0];
        int i26 = f27189d + 39;
        f27188c = i26 % 128;
        if (i26 % 2 != 0) {
            int hashCode2 = i02.f27190a.hashCode() << 112;
            int i27 = -(-i02.f27191b.hashCode());
            hashCode = (hashCode2 & i27) + (i27 | hashCode2);
        } else {
            hashCode = i02.f27191b.hashCode() + (i02.f27190a.hashCode() * 31);
        }
        return Integer.valueOf(hashCode);
    }

    public final String a() {
        int i10 = f27188c;
        int i11 = (i10 ^ 15) + ((i10 & 15) << 1);
        int i12 = i11 % 128;
        f27189d = i12;
        if (i11 % 2 == 0) {
            throw null;
        }
        int i13 = (i12 & 91) + (i12 | 91);
        f27188c = i13 % 128;
        if (i13 % 2 == 0) {
            return this.f27190a;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        int i10 = f27189d;
        int i11 = ((i10 | 27) << 1) - (i10 ^ 27);
        f27188c = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        if (this == obj) {
            f27188c = ((i10 & 85) + (i10 | 85)) % 128;
            return true;
        }
        if (!(obj instanceof I0)) {
            int i12 = i10 + 125;
            f27188c = i12 % 128;
            return i12 % 2 != 0;
        }
        I0 i02 = (I0) obj;
        if (!Intrinsics.areEqual(this.f27190a, i02.f27190a)) {
            int i13 = (f27189d + 39) % 128;
            f27188c = i13;
            f27189d = (i13 + 97) % 128;
            return false;
        }
        if (Intrinsics.areEqual(this.f27191b, i02.f27191b)) {
            return true;
        }
        int i14 = f27188c;
        f27189d = (((i14 | LocationRequest.PRIORITY_NO_POWER) << 1) - (i14 ^ LocationRequest.PRIORITY_NO_POWER)) % 128;
        return false;
    }

    public final int hashCode() {
        int a2 = bx.a();
        return ((Integer) b(new Object[]{this}, bx.a(), 27784300, bx.a(), bx.a(), a2, -27784300)).intValue();
    }

    public final String toString() {
        int a2 = bx.a();
        return (String) b(new Object[]{this}, bx.a(), 1381410949, bx.a(), bx.a(), a2, -1381410948);
    }
}
