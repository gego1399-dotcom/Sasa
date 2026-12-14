package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import android.os.SystemClock;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.g2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1946g2 {

    /* renamed from: f, reason: collision with root package name */
    public static int f28086f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f28087g = 1;

    /* renamed from: h, reason: collision with root package name */
    public static int f28088h;

    /* renamed from: i, reason: collision with root package name */
    public static int f28089i;

    /* renamed from: a, reason: collision with root package name */
    public final Location f28090a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f28091b;

    /* renamed from: c, reason: collision with root package name */
    public final List f28092c;

    /* renamed from: d, reason: collision with root package name */
    public final long f28093d;

    /* renamed from: e, reason: collision with root package name */
    public final C1973m f28094e;

    public C1946g2(Location location, boolean z5, List list, long j10, C1973m c1973m) {
        this.f28090a = location;
        this.f28091b = z5;
        this.f28092c = list;
        this.f28093d = j10;
        this.f28094e = c1973m;
    }

    public static /* synthetic */ Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i13;
        int i17 = ~i10;
        int i18 = ~(i16 | i17 | i12);
        int i19 = ~i12;
        int i20 = i18 | (~(i16 | i19 | i10));
        int i21 = (~(i12 | i17)) | i16 | (~(i19 | i10));
        int i22 = (892338176 * i15) + ((-1446510592) * i14) + ((-89653248) * i11) + (1305971684 * i21) + ((-1305971684) * i17) + (i20 * (-1305971684)) + ((-1395624931) * i10) + ((1216318437 * i13) - 781189120);
        int j10 = Re.j.j(i15, -1897213938, (1112421973 * i14) + i13 + i10 + i11);
        int i23 = i21 * 980;
        int i24 = i11 * 2010091741;
        int i25 = i14 * (-1378896031);
        int i26 = i15 * 856652822;
        int k10 = Re.j.k(j10, 563281920, i26 + i25 + i24 + i23 + (i17 * (-980)) + (i20 * (-980)) + (i10 * 2010090761) + (i13 * 2010092721) + 1217064380, -1077346304, ((-1657864192) * j10) + i22);
        if (k10 == 1) {
            int i27 = (f28086f + 113) % 128;
            f28087g = i27;
            f28086f = (((i27 | 111) << 1) - (i27 ^ 111)) % 128;
            return "";
        }
        if (k10 == 2) {
            C1946g2 c1946g2 = (C1946g2) objArr[0];
            int i28 = f28087g;
            int i29 = (i28 & 39) + (i28 | 39);
            f28086f = i29 % 128;
            int i30 = i29 % 2;
            List list = c1946g2.f28092c;
            if (i30 != 0) {
                int i31 = 5 / 0;
            }
            return list;
        }
        if (k10 == 3) {
            C1946g2 c1946g22 = (C1946g2) objArr[0];
            int i32 = f28087g;
            int i33 = (i32 ^ 79) + ((i32 & 79) << 1);
            f28086f = i33 % 128;
            int i34 = i33 % 2;
            List list2 = c1946g22.f28092c;
            if (i34 == 0) {
                return list2;
            }
            throw null;
        }
        C1946g2 c1946g23 = (C1946g2) objArr[0];
        Object obj = objArr[1];
        int i35 = f28087g;
        int i36 = (i35 + 1) % 128;
        f28086f = i36;
        if (c1946g23 == obj) {
            int i37 = ((i36 & 53) + (i36 | 53)) % 128;
            f28087g = i37;
            f28086f = (i37 + 115) % 128;
            return Boolean.TRUE;
        }
        if (!(obj instanceof C1946g2)) {
            int i38 = (i35 & 91) + (i35 | 91);
            f28086f = i38 % 128;
            if (i38 % 2 == 0) {
                return Boolean.FALSE;
            }
            throw null;
        }
        C1946g2 c1946g24 = (C1946g2) obj;
        if (!Intrinsics.areEqual(c1946g23.f28090a, c1946g24.f28090a)) {
            int i39 = f28087g;
            int i40 = (i39 ^ 53) + ((i39 & 53) << 1);
            f28086f = i40 % 128;
            if (i40 % 2 == 0) {
                return Boolean.FALSE;
            }
            throw null;
        }
        if (c1946g23.f28091b != c1946g24.f28091b) {
            return Boolean.FALSE;
        }
        if (!Intrinsics.areEqual(c1946g23.f28092c, c1946g24.f28092c)) {
            int i41 = f28086f;
            f28087g = ((i41 ^ 41) + ((i41 & 41) << 1)) % 128;
            return Boolean.FALSE;
        }
        if (c1946g23.f28093d == c1946g24.f28093d) {
            if (!Intrinsics.areEqual(c1946g23.f28094e, c1946g24.f28094e)) {
                return Boolean.FALSE;
            }
            int i42 = f28087g;
            f28086f = ((i42 ^ 89) + ((i42 & 89) << 1)) % 128;
            return Boolean.TRUE;
        }
        int i43 = f28086f + 21;
        int i44 = i43 % 128;
        f28087g = i44;
        boolean z5 = i43 % 2 == 0;
        f28086f = (i44 + 21) % 128;
        return Boolean.valueOf(z5);
    }

    public static int b() {
        int i10 = f28088h;
        int i11 = i10 % 8499434;
        f28088h = i10 + 1;
        if (i11 != 0) {
            return f28089i;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f28089i = elapsedRealtime;
        return elapsedRealtime;
    }

    public final boolean equals(Object obj) {
        return ((Boolean) a(new Object[]{this, obj}, -1522723654, b(), b(), 1522723654, b(), b())).booleanValue();
    }

    public final int hashCode() {
        int hashCode;
        int i10 = f28086f;
        f28087g = (i10 + 125) % 128;
        Location location = this.f28090a;
        if (location == null) {
            f28087g = (((i10 | 51) << 1) - (i10 ^ 51)) % 128;
            hashCode = 0;
        } else {
            hashCode = location.hashCode();
            int i11 = f28086f;
            f28087g = ((i11 & 79) + (i11 | 79)) % 128;
        }
        int i12 = hashCode * 31;
        int hashCode2 = Boolean.hashCode(this.f28091b);
        int i13 = (i12 & hashCode2) + (i12 | hashCode2);
        int i14 = i13 * 31;
        int hashCode3 = this.f28092c.hashCode();
        int identityHashCode = System.identityHashCode(this);
        int i15 = ((hashCode3 * 615) - (~(i13 * (-19003)))) - 1;
        int i16 = ~hashCode3;
        int i17 = ~((i16 & i14) | (i16 ^ i14));
        int i18 = ~i14;
        int i19 = (i15 - (~(((identityHashCode | i17) | (~((i18 ^ hashCode3) | (i18 & hashCode3)))) * 614))) - 1;
        int i20 = ~hashCode3;
        int i21 = ~identityHashCode;
        int i22 = ~((i20 ^ i21) | (i20 & i21));
        int i23 = -(-(((i17 & i22) | (i22 ^ i17) | (~((i21 ^ i14) | (i21 & i14)))) * (-1228)));
        int i24 = ((i19 | i23) << 1) - (i23 ^ i19);
        int i25 = ~((i20 ^ i18) | (i20 & i18) | (~identityHashCode));
        int i26 = (hashCode3 & i21) | (i21 ^ hashCode3);
        int i27 = ~((i14 & i26) | (i26 ^ i14));
        int i28 = ((((i27 & i25) | (i25 ^ i27)) * 614) + i24) * 31;
        int hashCode4 = Long.hashCode(this.f28093d);
        int i29 = ((i28 | hashCode4) << 1) - (i28 ^ hashCode4);
        int i30 = i29 * 31;
        int hashCode5 = this.f28094e.hashCode();
        int identityHashCode2 = System.identityHashCode(this);
        int i31 = hashCode5 * (-375);
        int i32 = -(-(i29 * (-11625)));
        int i33 = ((i31 | i32) << 1) - (i32 ^ i31);
        int i34 = ~hashCode5;
        int i35 = ~i30;
        int i36 = (~((i35 & i34) | (i34 ^ i35))) | identityHashCode2;
        int i37 = (hashCode5 ^ i30) | (hashCode5 & i30);
        int i38 = ~i37;
        int i39 = ((i36 & i38) | (i36 ^ i38)) * 376;
        int i40 = (i33 & i39) + (i39 | i33);
        int i41 = ~(hashCode5 | (~identityHashCode2));
        int i42 = ~i37;
        int i43 = -(-(((i41 & i42) | (i41 ^ i42)) * (-376)));
        int i44 = ((i40 | i43) << 1) - (i43 ^ i40);
        int i45 = ~((i34 ^ identityHashCode2) | (i34 & identityHashCode2));
        int i46 = -(-(((i30 & i45) | (i30 ^ i45)) * 376));
        int i47 = (i44 ^ i46) + ((i46 & i44) << 1);
        int i48 = f28087g;
        f28086f = (((i48 | 17) << 1) - (i48 ^ 17)) % 128;
        return i47;
    }

    public final String toString() {
        return (String) a(new Object[]{this}, -1120885009, b(), b(), 1120885010, b(), b());
    }
}
