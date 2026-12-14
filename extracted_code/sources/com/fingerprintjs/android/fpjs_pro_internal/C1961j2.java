package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.google.android.gms.location.LocationRequest;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/j2;", "", "d", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.j2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* data */ class C1961j2 {

    /* renamed from: e, reason: collision with root package name */
    public static int f28238e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f28239f = 1;

    /* renamed from: a, reason: collision with root package name */
    public final int f28240a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28241b;

    /* renamed from: c, reason: collision with root package name */
    public final C1973m f28242c;

    public C1961j2(int i10, long j10, C1973m c1973m) {
        this.f28240a = i10;
        this.f28241b = j10;
        this.f28242c = c1973m;
    }

    public static Serializable a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i12;
        int i17 = ~i11;
        int i18 = ~i14;
        int i19 = (~(i16 | i17 | i18)) | (~(i12 | i11));
        int i20 = ~(i14 | i11);
        int i21 = i19 | i20;
        int i22 = ~(i16 | i11);
        int i23 = i20 | i16 | (~(i17 | i18));
        int i24 = (469762048 * i13) + ((-1337982976) * i15) + ((-88080384) * i10) + ((-325430244) * i23) + (325430244 * i22) + (i21 * 325430244) + (237349861 * i11) + ((-413510627) * i12) + 1558183936;
        int j10 = Re.j.j(i13, 1735201104, (1349231875 * i15) + i12 + i11 + i10);
        if (Re.j.k(j10, -417333248, (i13 * (-1872492752)) + (i15 * (-66979019)) + (i10 * 236313959) + (i23 * 836) + (i22 * (-836)) + (i21 * (-836)) + (i11 * 236313123) + ((i12 * 236314795) - 374860141), 639631360, (1272971264 * j10) + i24) != 1) {
            C1961j2 c1961j2 = (C1961j2) objArr[0];
            int i25 = f28239f;
            f28238e = ((i25 ^ 7) + ((i25 & 7) << 1)) % 128;
            String vD14832N6715 = P28427.Z1.f27535e.vD14832N6715();
            int i26 = c1961j2.f28240a;
            C1973m c1973m = c1961j2.f28242c;
            Map q5 = kotlin.collections.y.q(new Pair(vD14832N6715, Integer.valueOf(i26)), new Pair(P28427.C1881v5.f27714e.vD14832N6715(), Long.valueOf(c1961j2.f28241b)), new Pair(P28427.A1.f27336e.vD14832N6715(), Long.valueOf(c1973m.f28280a)), new Pair(P28427.C1891x.f27724e.vD14832N6715(), Long.valueOf(c1973m.f28281b)));
            f28239f = (f28238e + 121) % 128;
            return (Serializable) q5;
        }
        C1961j2 c1961j22 = (C1961j2) objArr[0];
        Object obj = objArr[1];
        int i27 = f28238e;
        int i28 = ((i27 & 49) + (i27 | 49)) % 128;
        f28239f = i28;
        if (c1961j22 == obj) {
            int i29 = i27 + 79;
            f28239f = i29 % 128;
            return i29 % 2 == 0 ? Boolean.FALSE : Boolean.TRUE;
        }
        if (!(obj instanceof C1961j2)) {
            f28238e = ((i28 & 15) + (i28 | 15)) % 128;
            return Boolean.FALSE;
        }
        C1961j2 c1961j23 = (C1961j2) obj;
        if (c1961j22.f28240a != c1961j23.f28240a) {
            f28238e = (((i28 | 107) << 1) - (i28 ^ 107)) % 128;
            return Boolean.FALSE;
        }
        if (c1961j22.f28241b == c1961j23.f28241b) {
            return !Intrinsics.areEqual(c1961j22.f28242c, c1961j23.f28242c) ? Boolean.FALSE : Boolean.TRUE;
        }
        int vD14832N67152 = C1927c3.vD14832N6715();
        int i30 = ~vD14832N67152;
        int i31 = ((~(98836025 | i30)) * (-560)) + 1559096876;
        int i32 = -(-((~((vD14832N67152 & (-1880629507)) | ((-1880629507) ^ vD14832N67152))) * (-560)));
        int i33 = (((i31 & i32) + (i32 | i31)) - (~(((~(1885090579 | i30)) | 94374952) * 560))) - 1;
        int vD14832N67153 = C1927c3.vD14832N6715();
        int i34 = ~vD14832N67153;
        int i35 = ~((1873772011 & i34) | (1873772011 ^ i34));
        int i36 = (((-1182062386) - (~(((~((vD14832N67153 & (-252140907)) | ((-252140907) ^ vD14832N67153))) | ((i35 & 134234376) | (i35 ^ 134234376))) * (-68)))) - (~((~((-252140907) | ((1755865481 ^ i34) | (1755865481 & i34)))) * (-68)))) - 1;
        int i37 = (1755865481 | (~((i34 & 252140906) | (252140906 ^ i34)))) * 68;
        return i33 <= (i36 ^ i37) + ((i37 & i36) << 1) ? Boolean.TRUE : Boolean.FALSE;
    }

    public final boolean equals(Object obj) {
        int vD14832N6715 = C1927c3.vD14832N6715();
        return ((Boolean) a(new Object[]{this, obj}, C1927c3.vD14832N6715(), -365831209, 365831210, C1927c3.vD14832N6715(), vD14832N6715, C1927c3.vD14832N6715())).booleanValue();
    }

    public final int hashCode() {
        int i10 = f28239f;
        f28238e = ((i10 & 97) + (i10 | 97)) % 128;
        int hashCode = Integer.hashCode(this.f28240a) * 31;
        int hashCode2 = Long.hashCode(this.f28241b);
        int i11 = (hashCode ^ hashCode2) + ((hashCode & hashCode2) << 1);
        int i12 = i11 * 31;
        int hashCode3 = this.f28242c.hashCode();
        int vD14832N6715 = C1927c3.vD14832N6715();
        int i13 = hashCode3 * (-103);
        int i14 = -(-(i11 * (-3193)));
        int i15 = ((i13 | i14) << 1) - (i14 ^ i13);
        int i16 = ~hashCode3;
        int i17 = ~i12;
        int i18 = ~((i16 & i17) | (i16 ^ i17));
        int i19 = ~i12;
        int i20 = ~((i19 & vD14832N6715) | (i19 ^ vD14832N6715));
        int i21 = ((i18 & i20) | (i18 ^ i20)) * LocationRequest.PRIORITY_LOW_POWER;
        int i22 = (i15 & i21) + (i21 | i15);
        int i23 = ~vD14832N6715;
        int i24 = (i23 & hashCode3) | (i23 ^ hashCode3);
        int i25 = (~((i12 & i24) | (i24 ^ i12))) * (-104);
        int i26 = (i22 & i25) + (i25 | i22);
        int i27 = ((hashCode3 ^ vD14832N6715) | (hashCode3 & vD14832N6715)) * LocationRequest.PRIORITY_LOW_POWER;
        int i28 = (i26 & i27) + (i27 | i26);
        int i29 = f28239f + 31;
        f28238e = i29 % 128;
        if (i29 % 2 != 0) {
            int i30 = 24 / 0;
        }
        return i28;
    }

    public final String toString() {
        int i10 = f28238e;
        f28239f = ((i10 & 81) + (i10 | 81)) % 128;
        return "";
    }
}
