package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "b", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1919b0 extends Lambda implements Function0<List<? extends String>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27938d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27939e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M4296 f27940c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1919b0(M4296 m4296) {
        super(0);
        this.f27940c = m4296;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0080, code lost:
    
        r0 = r1.component9(r0);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r1 = com.fingerprintjs.android.fpjs_pro_internal.C1919b0.f27939e + 61;
        com.fingerprintjs.android.fpjs_pro_internal.C1919b0.f27938d = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0091, code lost:
    
        if ((r1 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0093, code lost:
    
        r1 = 90 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0097, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        if (com.fingerprintjs.android.fpjs_pro_internal.C1925c1.a() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x004a, code lost:
    
        if (com.fingerprintjs.android.fpjs_pro_internal.C1925c1.a() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x009e, code lost:
    
        throw new com.fingerprintjs.android.fpjs_pro_internal.C1920b1(null, null, 3, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> b() {
        /*
            r11 = this;
            com.fingerprintjs.android.fpjs_pro_internal.M4296 r0 = r11.f27940c
            com.fingerprintjs.android.fpjs_pro_internal.bh r1 = r0.f27281a
            int r2 = com.fingerprintjs.android.fpjs_pro_internal.C1919b0.f27938d
            r3 = r2 | 35
            int r3 = r3 << 1
            r2 = r2 ^ 35
            int r3 = r3 - r2
            int r2 = r3 % 128
            com.fingerprintjs.android.fpjs_pro_internal.C1919b0.f27939e = r2
            int r3 = r3 % 2
            r2 = 0
            if (r3 != 0) goto L4e
            int r3 = com.fingerprintjs.android.fpjs_pro_internal.M4296.f27275e
            int r3 = r3 + 7
            int r4 = r3 % 128
            com.fingerprintjs.android.fpjs_pro_internal.M4296.f27276f = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L4d
            java.lang.Object[] r4 = new java.lang.Object[]{r0}
            int r5 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            int r8 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            int r7 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            int r9 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            r10 = -1423730058(0xffffffffab239a76, float:-5.812359E-13)
            r6 = 1423730058(0x54dc658a, float:7.5727708E12)
            java.lang.Object r0 = com.fingerprintjs.android.fpjs_pro_internal.M4296.f(r4, r5, r6, r7, r8, r9, r10)
            java.util.List r0 = (java.util.List) r0
            boolean r3 = com.fingerprintjs.android.fpjs_pro_internal.C1925c1.a()
            r4 = 96
            int r4 = r4 / 0
            if (r3 == 0) goto L98
            goto L80
        L4d:
            throw r2
        L4e:
            int r3 = com.fingerprintjs.android.fpjs_pro_internal.M4296.f27275e
            int r3 = r3 + 7
            int r4 = r3 % 128
            com.fingerprintjs.android.fpjs_pro_internal.M4296.f27276f = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L9f
            java.lang.Object[] r4 = new java.lang.Object[]{r0}
            int r5 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            int r8 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            int r7 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            int r9 = com.fingerprintjs.android.fpjs_pro_internal.bh.a()
            r10 = -1423730058(0xffffffffab239a76, float:-5.812359E-13)
            r6 = 1423730058(0x54dc658a, float:7.5727708E12)
            java.lang.Object r0 = com.fingerprintjs.android.fpjs_pro_internal.M4296.f(r4, r5, r6, r7, r8, r9, r10)
            java.util.List r0 = (java.util.List) r0
            boolean r3 = com.fingerprintjs.android.fpjs_pro_internal.C1925c1.a()
            if (r3 == 0) goto L98
        L80:
            java.util.List r0 = r1.component9(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = com.fingerprintjs.android.fpjs_pro_internal.C1919b0.f27939e
            int r1 = r1 + 61
            int r2 = r1 % 128
            com.fingerprintjs.android.fpjs_pro_internal.C1919b0.f27938d = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L97
            r1 = 90
            int r1 = r1 / 0
        L97:
            return r0
        L98:
            com.fingerprintjs.android.fpjs_pro_internal.b1 r0 = new com.fingerprintjs.android.fpjs_pro_internal.b1
            r1 = 3
            r0.<init>(r2, r2, r1, r2)
            throw r0
        L9f:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1919b0.b():java.util.List");
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends String> invoke() {
        int i10 = f27938d;
        int i11 = (i10 & 113) + (i10 | 113);
        f27939e = i11 % 128;
        if (i11 % 2 != 0) {
            return b();
        }
        b();
        throw null;
    }
}
