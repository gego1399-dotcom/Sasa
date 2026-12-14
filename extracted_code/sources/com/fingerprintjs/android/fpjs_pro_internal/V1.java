package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.component2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class V1 extends gF31878 {

    /* renamed from: h, reason: collision with root package name */
    public static int f27816h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f27817i = 1;

    /* renamed from: f, reason: collision with root package name */
    public final String f27818f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f27819g;

    public V1(Object obj, String str) {
        super(str, obj, component2.a.f27995e, null);
        this.f27818f = str;
        this.f27819g = obj;
    }

    public static /* synthetic */ Object d(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i15;
        int i17 = ~((~i11) | i16);
        int i18 = ~(i13 | i16);
        int i19 = i17 | i18;
        int i20 = i18 | i11;
        int i21 = ~(i16 | i11);
        int i22 = (1290797056 * i12) + ((-767557632) * i10) + ((-837287936) * i14) + (189531495 * i21) + ((-189531495) * i20) + (i19 * 189531495) + ((-647756440) * i11) + (((-1026819430) * i15) - 865599488);
        int j10 = Re.j.j(i12, 977123338, (1577873432 * i10) + i15 + i11 + i14);
        if (Re.j.k(j10, 70909952, (i12 * (-1884272278)) + (i10 * 1546282648) + (i14 * (-1177406223)) + (i21 * 503) + (i20 * (-503)) + (i19 * 503) + (i11 * (-1177405720)) + (i15 * (-1177406726)) + 1326046462, 451280896, ((-539361280) * j10) + i22) != 1) {
            V1 v12 = (V1) objArr[0];
            int i23 = f27817i;
            f27816h = ((i23 & 9) + (i23 | 9)) % 128;
            String str = "SignalSuccess(name=" + v12.f27818f + ", value=" + v12.f27819g + ")";
            f27817i = (f27816h + 111) % 128;
            return str;
        }
        V1 v13 = (V1) objArr[0];
        Object obj = objArr[1];
        int i24 = f27817i;
        int i25 = ((i24 | 111) << 1) - (i24 ^ 111);
        int i26 = i25 % 128;
        f27816h = i26;
        if (i25 % 2 != 0) {
            throw null;
        }
        if (v13 == obj) {
            int i27 = i26 + 85;
            f27817i = i27 % 128;
            int i28 = i27 % 2;
            Boolean bool = Boolean.TRUE;
            if (i28 == 0) {
            }
            return bool;
        }
        if (!(obj instanceof V1)) {
            f27816h = ((i24 ^ 107) + ((i24 & 107) << 1)) % 128;
            return Boolean.FALSE;
        }
        V1 v14 = (V1) obj;
        if (!Intrinsics.areEqual(v13.f27818f, v14.f27818f)) {
            int i29 = f27817i;
            f27816h = ((i29 & 15) + (i29 | 15)) % 128;
            return Boolean.FALSE;
        }
        if (Intrinsics.areEqual(v13.f27819g, v14.f27819g)) {
            return Boolean.TRUE;
        }
        int i30 = f27816h;
        f27817i = (((i30 | 23) << 1) - (i30 ^ 23)) % 128;
        return Boolean.FALSE;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.gF31878
    public final String a() {
        int i10 = f27817i;
        int i11 = (((i10 | 59) << 1) - (i10 ^ 59)) % 128;
        f27816h = i11;
        f27817i = ((i11 & 29) + (i11 | 29)) % 128;
        return this.f27818f;
    }

    public final boolean equals(Object obj) {
        return ((Boolean) d(new Object[]{this, obj}, copy$D8871.component5(), -1643864655, copy$D8871.component5(), copy$D8871.component5(), copy$D8871.component5(), 1643864656)).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if ((r3 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        if (r3 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001b, code lost:
    
        if (r3 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0035, code lost:
    
        r1 = r3.hashCode();
        r3 = com.fingerprintjs.android.fpjs_pro_internal.V1.f27816h;
        com.fingerprintjs.android.fpjs_pro_internal.V1.f27817i = ((r3 & 69) + (r3 | 69)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        r1 = com.fingerprintjs.android.fpjs_pro_internal.V1.f27817i;
        r3 = (r1 & 107) + (r1 | 107);
        com.fingerprintjs.android.fpjs_pro_internal.V1.f27816h = r3 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int hashCode() {
        /*
            r5 = this;
            int r0 = com.fingerprintjs.android.fpjs_pro_internal.V1.f27816h
            r1 = r0 | 13
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 ^ 13
            int r1 = r1 - r0
            int r0 = r1 % 128
            com.fingerprintjs.android.fpjs_pro_internal.V1.f27817i = r0
            int r1 = r1 % 2
            java.lang.String r0 = r5.f27818f
            java.lang.Object r3 = r5.f27819g
            int r0 = r0.hashCode()
            if (r1 != 0) goto L1e
            int r0 = r0 << 12
            if (r3 != 0) goto L35
            goto L22
        L1e:
            int r0 = r0 * 31
            if (r3 != 0) goto L35
        L22:
            int r1 = com.fingerprintjs.android.fpjs_pro_internal.V1.f27817i
            r3 = r1 & 107(0x6b, float:1.5E-43)
            r1 = r1 | 107(0x6b, float:1.5E-43)
            int r3 = r3 + r1
            int r1 = r3 % 128
            com.fingerprintjs.android.fpjs_pro_internal.V1.f27816h = r1
            int r3 = r3 % 2
            if (r3 == 0) goto L33
            r1 = r2
            goto L44
        L33:
            r1 = 0
            goto L44
        L35:
            int r1 = r3.hashCode()
            int r3 = com.fingerprintjs.android.fpjs_pro_internal.V1.f27816h
            r4 = r3 & 69
            r3 = r3 | 69
            int r4 = r4 + r3
            int r4 = r4 % 128
            com.fingerprintjs.android.fpjs_pro_internal.V1.f27817i = r4
        L44:
            int r1 = -r1
            int r1 = -r1
            r3 = r0 ^ r1
            r0 = r0 & r1
            int r0 = r0 << r2
            int r3 = r3 + r0
            int r0 = com.fingerprintjs.android.fpjs_pro_internal.V1.f27817i
            int r0 = r0 + 77
            int r0 = r0 % 128
            com.fingerprintjs.android.fpjs_pro_internal.V1.f27816h = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.V1.hashCode():int");
    }

    public final String toString() {
        return (String) d(new Object[]{this}, copy$D8871.component5(), -790822268, copy$D8871.component5(), copy$D8871.component5(), copy$D8871.component5(), 790822268);
    }
}
