package com.fingerprintjs.android.fpjs_pro_internal;

import com.google.android.gms.location.LocationRequest;

/* loaded from: classes3.dex */
public final class q3 {

    /* renamed from: d, reason: collision with root package name */
    public static int f28372d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28373e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f28374a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28375b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28376c;

    public q3(String str, String str2, String str3) {
        this.f28374a = str;
        this.f28375b = str2;
        this.f28376c = str3;
    }

    public static /* synthetic */ String a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i13;
        int i17 = ~((~i12) | i16);
        int i18 = (~i10) | (~(i16 | i12));
        int i19 = i12 | i10 | i16;
        int i20 = (1566572544 * i15) + (1462763520 * i14) + (1798307840 * i11) + ((-1309823443) * i19) + (1309823443 * i18) + (i17 * 1309823443) + (488484398 * i13) + (((-1186836012) * i10) - 711983104);
        int j10 = Re.j.j(i15, -1141649966, (1635157569 * i14) + i10 + i13 + i11);
        int i21 = i18 * (-227);
        int i22 = i19 * 227;
        int i23 = i11 * 1521345871;
        int i24 = i14 * (-1382509809);
        int i25 = i15 * 37969358;
        int k10 = Re.j.k(j10, -671350784, i25 + i24 + i23 + i22 + i21 + (i17 * (-227)) + (i13 * 1521346098) + (i10 * 1521345644) + 2088555610, -1069809664, (1631846400 * j10) + i20);
        if (k10 == 1) {
            q3 q3Var = (q3) objArr[0];
            int i26 = f28373e;
            int i27 = i26 + 7;
            f28372d = i27 % 128;
            int i28 = i27 % 2;
            String str = q3Var.f28376c;
            if (i28 != 0) {
                throw null;
            }
            int i29 = i26 + 21;
            f28372d = i29 % 128;
            if (i29 % 2 == 0) {
                return str;
            }
            throw null;
        }
        if (k10 != 2) {
            q3 q3Var2 = (q3) objArr[0];
            int i30 = f28373e + 85;
            f28372d = i30 % 128;
            int i31 = i30 % 2;
            String str2 = q3Var2.f28375b;
            if (i31 == 0) {
                return str2;
            }
            throw null;
        }
        q3 q3Var3 = (q3) objArr[0];
        int i32 = f28372d + 71;
        f28373e = i32 % 128;
        if (i32 % 2 == 0) {
            String str3 = q3Var3.f28374a;
            throw null;
        }
        String str4 = q3Var3.f28374a;
        int identityHashCode = System.identityHashCode(q3Var3);
        int i33 = (((-209370750) ^ identityHashCode) | ((-209370750) & identityHashCode)) * (-859);
        int i34 = ((-778473982) & i33) + (i33 | (-778473982));
        int i35 = ~identityHashCode;
        int i36 = ~(((-209370750) & i35) | (i35 ^ (-209370750)));
        int i37 = ~((identityHashCode & (-814039043)) | ((-814039043) ^ identityHashCode));
        int i38 = -(-(((i37 & i36) | (i36 ^ i37)) * 859));
        int i39 = ((i34 | i38) << 1) - (i38 ^ i34);
        int i40 = ~(((-1017466920) & i35) | ((-1017466920) ^ i35));
        int i41 = (((i40 & 203427877) | (i40 ^ 203427877)) * 859) + i39;
        int b7 = A3.b();
        int i42 = ~b7;
        int i43 = ~((-411320645) | i42);
        int i44 = ~((-559953449) | b7);
        int i45 = ((i43 & i44) | (i43 ^ i44)) * 988;
        int i46 = ((-61885088) & i45) + (i45 | (-61885088));
        int i47 = (i46 & (-1637095860)) + ((-1637095860) | i46);
        int i48 = ~(b7 | (-480233926));
        int i49 = (i48 & 68913281) | (68913281 ^ i48);
        int i50 = ~((i42 & (-971274093)) | (i42 ^ (-971274093)) | 480233925);
        int i51 = ((i49 & i50) | (i49 ^ i50)) * 988;
        if (i41 > (i47 ^ i51) + ((i51 & i47) << 1)) {
            return str4;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00b0, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b1, code lost:
    
        r8 = (com.fingerprintjs.android.fpjs_pro_internal.q3) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00bb, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.f28374a, r8.f28374a) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00bd, code lost:
    
        r8 = com.fingerprintjs.android.fpjs_pro_internal.q3.f28373e;
        r0 = ((r8 & 49) + (r8 | 49)) % 128;
        com.fingerprintjs.android.fpjs_pro_internal.q3.f28372d = r0;
        com.fingerprintjs.android.fpjs_pro_internal.q3.f28373e = (((r0 | 67) << 1) - (r0 ^ 67)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00d2, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00db, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.f28375b, r8.f28375b) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00dd, code lost:
    
        r8 = (com.fingerprintjs.android.fpjs_pro_internal.q3.f28373e + 5) % 128;
        com.fingerprintjs.android.fpjs_pro_internal.q3.f28372d = r8;
        com.fingerprintjs.android.fpjs_pro_internal.q3.f28373e = ((r8 & 73) + (r8 | 73)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ee, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00f7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.f28376c, r8.f28376c) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00f9, code lost:
    
        java.lang.System.identityHashCode(r7);
        com.fingerprintjs.android.fpjs_pro_internal.A3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ff, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0100, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0096, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.q3.f28373e = (com.fingerprintjs.android.fpjs_pro_internal.q3.f28372d + 95) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0091, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x00a1, code lost:
    
        if ((r8 instanceof com.fingerprintjs.android.fpjs_pro_internal.q3) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x00a3, code lost:
    
        r8 = com.fingerprintjs.android.fpjs_pro_internal.q3.f28372d + 121;
        com.fingerprintjs.android.fpjs_pro_internal.q3.f28373e = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x00ad, code lost:
    
        if ((r8 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00af, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.q3.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        f28372d = (f28373e + 1) % 128;
        int hashCode = this.f28374a.hashCode();
        int i10 = hashCode * 31;
        int hashCode2 = this.f28375b.hashCode();
        int b7 = A3.b();
        int i11 = hashCode2 * 673;
        int i12 = hashCode * (-41633);
        int i13 = (i11 & i12) + (i12 | i11);
        int i14 = ~(hashCode2 | b7);
        int i15 = (i13 - (~(-(-(((i14 & i10) | (i10 ^ i14)) * 672))))) - 1;
        int i16 = ~hashCode2;
        int i17 = ~b7;
        int i18 = ((~((i16 & i17) | (i16 ^ i17))) | (~(b7 | i10))) * (-672);
        int i19 = (i15 ^ i18) + ((i18 & i15) << 1);
        int i20 = ~((~i10) | i17);
        int i21 = ~((~i10) | hashCode2);
        int i22 = ((i20 & i21) | (i20 ^ i21)) * 672;
        int hashCode3 = this.f28376c.hashCode() + ((((i19 | i22) << 1) - (i22 ^ i19)) * 31);
        int i23 = f28372d;
        f28373e = ((i23 & 77) + (i23 | 77)) % 128;
        return hashCode3;
    }

    public final String toString() {
        f28373e = (f28372d + LocationRequest.PRIORITY_NO_POWER) % 128;
        String q5 = A.B.q(j0.f.p("CameraInfo(cameraName=", this.f28374a, ", cameraType=", this.f28375b, ", cameraOrientation="), this.f28376c, ")");
        int i10 = f28373e;
        f28372d = ((i10 & 41) + (i10 | 41)) % 128;
        return q5;
    }
}
