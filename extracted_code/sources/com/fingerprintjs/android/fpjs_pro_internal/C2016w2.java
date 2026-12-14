package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/w2;", "", "l", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.w2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* data */ class C2016w2 {

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static int m = 0;
    public static int n = 1;

    /* renamed from: a, reason: collision with root package name */
    public final double f28499a;

    /* renamed from: b, reason: collision with root package name */
    public final double f28500b;

    /* renamed from: c, reason: collision with root package name */
    public final Float f28501c;

    /* renamed from: d, reason: collision with root package name */
    public final Double f28502d;

    /* renamed from: e, reason: collision with root package name */
    public final Float f28503e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f28504f;

    /* renamed from: g, reason: collision with root package name */
    public final String f28505g;

    /* renamed from: h, reason: collision with root package name */
    public final long f28506h;

    /* renamed from: i, reason: collision with root package name */
    public final int f28507i;

    /* renamed from: j, reason: collision with root package name */
    public final long f28508j;

    /* renamed from: k, reason: collision with root package name */
    public final C1973m f28509k;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/w2$a;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.w2$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static int f28510a = 0;

        /* renamed from: b, reason: collision with root package name */
        public static int f28511b = 1;

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public C2016w2(double d7, double d8, Float f6, Double d10, Float f10, boolean z5, String str, long j10, int i10, long j11, C1973m c1973m) {
        this.f28499a = d7;
        this.f28500b = d8;
        this.f28501c = f6;
        this.f28502d = d10;
        this.f28503e = f10;
        this.f28504f = z5;
        this.f28505g = str;
        this.f28506h = j10;
        this.f28507i = i10;
        this.f28508j = j11;
        this.f28509k = c1973m;
    }

    public static Serializable a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int hashCode;
        int hashCode2;
        int i16 = ~i11;
        int i17 = ~(i16 | i15);
        int i18 = (~(i16 | i13)) | i17;
        int i19 = ~i15;
        int i20 = ~(i19 | i11);
        int i21 = i17 | i20 | (~(i19 | i13));
        int i22 = (~((~i13) | i19)) | i17 | i20;
        int i23 = (-88866816) * i14;
        int i24 = ((-410517504) * i10) + (217841664 * i12) + i23 + (865627525 * i22) + ((-1731255050) * i21) + ((-1698084721) * i18) + (776760710 * i15) + ((-1820121865) * i11) + 1478230016;
        int j10 = Re.j.j(i10, 1794320298, ((-369695973) * i12) + i11 + i15 + i14);
        int i25 = 0;
        if (Re.j.k(j10, -1691287552, (i10 * (-1296121642)) + ((-1328892763) * i12) + (1872134975 * i14) + (i22 * 699) + (i21 * (-1398)) + (i18 * 2097) + (i15 * 1872135674) + ((i11 * 1872133577) - 2052485254), -1729036288, ((-175177728) * j10) + i24) != 1) {
            C2016w2 c2016w2 = (C2016w2) objArr[0];
            n = (m + 69) % 128;
            Pair pair = new Pair(P28427.C1818n6.f27651e.vD14832N6715(), c2016w2.f28499a + "," + c2016w2.f28500b);
            Pair pair2 = new Pair(P28427.C1877v1.f27710e.vD14832N6715(), c2016w2.f28502d);
            Pair pair3 = new Pair(P28427.O0.f27447e.vD14832N6715(), c2016w2.f28501c);
            Pair pair4 = new Pair(P28427.E5.f27372e.vD14832N6715(), c2016w2.f28503e);
            Pair pair5 = new Pair(P28427.Y0.f27527e.vD14832N6715(), Boolean.valueOf(c2016w2.f28504f));
            Pair pair6 = new Pair(P28427.I1.f27400e.vD14832N6715(), c2016w2.f28505g);
            Pair pair7 = new Pair(P28427.J1.f27408e.vD14832N6715(), Long.valueOf(c2016w2.f28506h));
            Pair pair8 = new Pair(P28427.Z1.f27535e.vD14832N6715(), Integer.valueOf(c2016w2.f28507i));
            Pair pair9 = new Pair(P28427.C1881v5.f27714e.vD14832N6715(), Long.valueOf(c2016w2.f28508j));
            String vD14832N6715 = P28427.A1.f27336e.vD14832N6715();
            C1973m c1973m = c2016w2.f28509k;
            Map q5 = kotlin.collections.y.q(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(vD14832N6715, Long.valueOf(c1973m.f28280a)), new Pair(P28427.C1891x.f27724e.vD14832N6715(), Long.valueOf(c1973m.f28281b)));
            int i26 = m + 83;
            n = i26 % 128;
            if (i26 % 2 == 0) {
                int i27 = 7 / 0;
            }
            return (Serializable) q5;
        }
        C2016w2 c2016w22 = (C2016w2) objArr[0];
        int hashCode3 = Double.hashCode(c2016w22.f28499a);
        int i28 = hashCode3 * 31;
        int hashCode4 = Double.hashCode(c2016w22.f28500b);
        int a2 = C1932d3.a();
        int i29 = ((hashCode4 * (-183)) - (~(hashCode3 * 5735))) - 1;
        int i30 = ~hashCode4;
        int i31 = ((i28 ^ i30) | (i28 & i30)) * (-368);
        int i32 = (i29 & i31) + (i29 | i31);
        int i33 = ~i28;
        int i34 = (hashCode4 ^ i33) | (hashCode4 & i33);
        int i35 = ~a2;
        int i36 = (((i34 & i35) | (i34 ^ i35)) * 184) + i32;
        int i37 = ~((i30 & i33) | (i30 ^ i33));
        int i38 = ~((i35 & hashCode4) | (i35 ^ hashCode4));
        int i39 = (i37 & i38) | (i37 ^ i38);
        int i40 = ~(i28 | hashCode4);
        int i41 = ((((i39 & i40) | (i39 ^ i40)) * 184) + i36) * 31;
        Float f6 = c2016w22.f28501c;
        if (f6 == null) {
            int i42 = m;
            n = (((i42 | 49) << 1) - (i42 ^ 49)) % 128;
            hashCode = 0;
        } else {
            hashCode = f6.hashCode();
        }
        int i43 = -(-hashCode);
        int i44 = ((i41 | i43) << 1) - (i41 ^ i43);
        int i45 = i44 * 31;
        Double d7 = c2016w22.f28502d;
        if (d7 == null) {
            int i46 = n;
            m = (((i46 | 63) << 1) - (i46 ^ 63)) % 128;
            hashCode2 = 0;
        } else {
            hashCode2 = d7.hashCode();
        }
        int a10 = C1932d3.a();
        int i47 = (i44 * (-15159)) + (hashCode2 * 491);
        int i48 = ~hashCode2;
        int i49 = ~i45;
        int i50 = (i48 | i49 | (~a10)) * (-490);
        int i51 = ((i47 | i50) << 1) - (i47 ^ i50);
        int i52 = ~((hashCode2 & i49) | (i49 ^ hashCode2));
        int i53 = ~((i49 & a10) | (i49 ^ a10));
        int i54 = -(-(((i53 & i52) | (i52 ^ i53)) * 490));
        int i55 = (i48 * 490) + (i51 & i54) + (i54 | i51);
        int i56 = i55 * 31;
        Float f10 = c2016w22.f28503e;
        if (f10 == null) {
            int i57 = n + 123;
            m = i57 % 128;
            if (i57 % 2 != 0) {
                i25 = 1;
            }
        } else {
            i25 = f10.hashCode();
            n = (m + 57) % 128;
        }
        int a11 = C1932d3.a();
        int i58 = ((i25 * (-433)) - (~(-(-(i55 * (-6696)))))) - 1;
        int i59 = ~i25;
        int i60 = ~a11;
        int i61 = ~((i59 ^ i60) | (i59 & i60));
        int i62 = ~i56;
        int i63 = ~((i62 ^ a11) | (i62 & a11));
        int i64 = (((i61 & i63) | (i61 ^ i63)) * 217) + i58;
        int i65 = ~((i59 ^ i62) | (i59 & i62));
        int i66 = ~((a11 & i59) | (i59 ^ a11));
        int i67 = (((i66 & i65) | (i65 ^ i66)) * 217) + i64;
        int i68 = ~((i62 & i60) | (i62 ^ i60));
        int i69 = ((i25 & i68) | (i25 ^ i68)) * 217;
        int i70 = ((i67 ^ i69) + ((i69 & i67) << 1)) * 31;
        int i71 = -(-Boolean.hashCode(c2016w22.f28504f));
        int i72 = ((i70 & i71) + (i71 | i70)) * 31;
        int i73 = -(-c2016w22.f28505g.hashCode());
        int i74 = ((i72 ^ i73) + ((i73 & i72) << 1)) * 31;
        int hashCode5 = Long.hashCode(c2016w22.f28506h);
        int i75 = (i74 ^ hashCode5) + ((hashCode5 & i74) << 1);
        int i76 = i75 * 31;
        int hashCode6 = Integer.hashCode(c2016w22.f28507i);
        int a12 = C1932d3.a();
        int i77 = hashCode6 * 284;
        int i78 = i75 * (-8742);
        int i79 = (i77 ^ i78) + ((i78 & i77) << 1);
        int i80 = ~hashCode6;
        int i81 = ~((i80 ^ i76) | (i80 & i76));
        int i82 = ~((i80 ^ a12) | (i80 & a12));
        int i83 = ((i81 & i82) | (i81 ^ i82)) * (-283);
        int i84 = (i79 & i83) + (i83 | i79);
        int i85 = ~i76;
        int i86 = -(-((~((hashCode6 & i85) | (i85 ^ hashCode6))) * 283));
        int i87 = ((i84 | i86) << 1) - (i86 ^ i84);
        int i88 = (i85 & i80) | (i80 ^ i85);
        int i89 = -(-((~((i88 & a12) | (i88 ^ a12))) * 283));
        int i90 = (((i87 | i89) << 1) - (i89 ^ i87)) * 31;
        int i91 = -(-Long.hashCode(c2016w22.f28508j));
        int i92 = ((i90 | i91) << 1) - (i91 ^ i90);
        int i93 = i92 * 31;
        int hashCode7 = c2016w22.f28509k.hashCode();
        int a13 = C1932d3.a();
        int i94 = ~hashCode7;
        int i95 = ((i93 | i94) * (-368)) + (i92 * 5735) + (hashCode7 * (-183));
        int i96 = ~i93;
        int i97 = (hashCode7 ^ i96) | (hashCode7 & i96);
        int i98 = ~a13;
        int i99 = (i95 - (~(-(-(((i97 & i98) | (i97 ^ i98)) * 184))))) - 1;
        int i100 = -(-(((~((hashCode7 & i93) | (hashCode7 ^ i93))) | (~((i94 ^ i96) | (i96 & i94))) | (~((i98 & hashCode7) | (i98 ^ hashCode7)))) * 184));
        return Integer.valueOf((i99 & i100) + (i100 | i99));
    }

    public final boolean equals(Object obj) {
        int i10 = (m + 103) % 128;
        n = i10;
        if (this == obj) {
            m = ((i10 & 117) + (i10 | 117)) % 128;
            return true;
        }
        if (!(obj instanceof C2016w2)) {
            m = (((i10 | 53) << 1) - (i10 ^ 53)) % 128;
            return false;
        }
        C2016w2 c2016w2 = (C2016w2) obj;
        if (Double.compare(this.f28499a, c2016w2.f28499a) != 0) {
            m = (n + 23) % 128;
            return false;
        }
        if (Double.compare(this.f28500b, c2016w2.f28500b) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.f28501c, c2016w2.f28501c)) {
            int i11 = m;
            int i12 = (i11 ^ 63) + ((i11 & 63) << 1);
            n = i12 % 128;
            return i12 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.f28502d, c2016w2.f28502d)) {
            int i13 = m + 57;
            n = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 57 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.f28503e, c2016w2.f28503e)) {
            int i15 = m;
            int i16 = (i15 & 55) + (i15 | 55);
            n = i16 % 128;
            return i16 % 2 == 0;
        }
        if (this.f28504f != c2016w2.f28504f) {
            int i17 = n;
            int i18 = ((i17 | 53) << 1) - (i17 ^ 53);
            m = i18 % 128;
            if (i18 % 2 != 0) {
                int i19 = 31 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.f28505g, c2016w2.f28505g)) {
            m = (n + 49) % 128;
            return false;
        }
        if (this.f28506h != c2016w2.f28506h) {
            return false;
        }
        if (this.f28507i != c2016w2.f28507i) {
            int i20 = m;
            n = ((i20 & 63) + (i20 | 63)) % 128;
            return false;
        }
        if (this.f28508j == c2016w2.f28508j) {
            if (!Intrinsics.areEqual(this.f28509k, c2016w2.f28509k)) {
                m = (n + 21) % 128;
                return false;
            }
            int i21 = n;
            m = ((i21 & 9) + (i21 | 9)) % 128;
            return true;
        }
        int i22 = m;
        int i23 = ((i22 & 77) + (i22 | 77)) % 128;
        n = i23;
        int i24 = (i23 ^ 19) + ((i23 & 19) << 1);
        m = i24 % 128;
        if (i24 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final int hashCode() {
        int a2 = C1932d3.a();
        int a10 = C1932d3.a();
        return ((Integer) a(new Object[]{this}, C1932d3.a(), 1761911008, C1932d3.a(), a2, a10, -1761911007)).intValue();
    }

    public final String toString() {
        int i10 = m;
        int i11 = i10 + 93;
        n = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 86 / 0;
        }
        int i13 = ((i10 | 23) << 1) - (i10 ^ 23);
        n = i13 % 128;
        if (i13 % 2 != 0) {
            return "";
        }
        throw null;
    }
}
