package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class pKZ implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final KDK f37856W;

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f37857b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f37858f9 = LazyKt.lazy(R4A.f36328b);
    public final SXL sVU = new SXL();

    public pKZ(Ssq ssq, KDK kdk) {
        this.f37857b = ssq;
        this.f37856W = kdk;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37858f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[Catch: all -> 0x000f, TryCatch #0 {all -> 0x000f, blocks: (B:3:0x0002, B:5:0x000c, B:6:0x0013, B:8:0x0021, B:9:0x0029, B:11:0x002f, B:13:0x003b, B:15:0x003e, B:18:0x0042, B:20:0x0066, B:22:0x0073, B:26:0x0086, B:28:0x008b, B:30:0x0090, B:31:0x0093, B:39:0x006e), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b A[Catch: all -> 0x000f, TryCatch #0 {all -> 0x000f, blocks: (B:3:0x0002, B:5:0x000c, B:6:0x0013, B:8:0x0021, B:9:0x0029, B:11:0x002f, B:13:0x003b, B:15:0x003e, B:18:0x0042, B:20:0x0066, B:22:0x0073, B:26:0x0086, B:28:0x008b, B:30:0x0090, B:31:0x0093, B:39:0x006e), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090 A[Catch: all -> 0x000f, TryCatch #0 {all -> 0x000f, blocks: (B:3:0x0002, B:5:0x000c, B:6:0x0013, B:8:0x0021, B:9:0x0029, B:11:0x002f, B:13:0x003b, B:15:0x003e, B:18:0x0042, B:20:0x0066, B:22:0x0073, B:26:0x0086, B:28:0x008b, B:30:0x0090, B:31:0x0093, B:39:0x006e), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    @Override // com.incognia.internal.P0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.yE r17, com.incognia.internal.WA r18) {
        /*
            r16 = this;
            r1 = r16
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lf
            com.incognia.internal.Ssq r0 = r1.f37857b     // Catch: java.lang.Throwable -> Lf
            com.incognia.internal.r3 r0 = r0.b()     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L12
            java.util.List r0 = r0.f37985V     // Catch: java.lang.Throwable -> Lf
            goto L13
        Lf:
            r0 = move-exception
            goto Laa
        L12:
            r0 = 0
        L13:
            com.incognia.internal.LA0 r2 = new com.incognia.internal.LA0     // Catch: java.lang.Throwable -> Lf
            com.incognia.internal.SXL r3 = r1.sVU     // Catch: java.lang.Throwable -> Lf
            r3.getClass()     // Catch: java.lang.Throwable -> Lf
            r3 = 1
            r5 = 0
            r7 = 0
            if (r0 == 0) goto L41
            java.util.List r8 = com.incognia.internal.SXL.f36397b     // Catch: java.lang.Throwable -> Lf
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Lf
            r9 = r5
            r11 = r7
        L29:
            boolean r12 = r8.hasNext()     // Catch: java.lang.Throwable -> Lf
            if (r12 == 0) goto L42
            java.lang.Object r12 = r8.next()     // Catch: java.lang.Throwable -> Lf
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> Lf
            boolean r12 = r0.contains(r12)     // Catch: java.lang.Throwable -> Lf
            if (r12 == 0) goto L3e
            long r12 = r3 << r11
            long r9 = r9 | r12
        L3e:
            int r11 = r11 + 1
            goto L29
        L41:
            r9 = r5
        L42:
            com.incognia.internal.SXL r8 = r1.sVU     // Catch: java.lang.Throwable -> Lf
            com.incognia.internal.KDK r11 = r1.f37856W     // Catch: java.lang.Throwable -> Lf
            java.lang.String r12 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r11 = r11.b(r12)     // Catch: java.lang.Throwable -> Lf
            com.incognia.internal.KDK r12 = r1.f37856W     // Catch: java.lang.Throwable -> Lf
            java.lang.String r13 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r12 = r12.b(r13)     // Catch: java.lang.Throwable -> Lf
            com.incognia.internal.KDK r13 = r1.f37856W     // Catch: java.lang.Throwable -> Lf
            r13.getClass()     // Catch: java.lang.Throwable -> Lf
            java.lang.String r14 = "android.permission.ACCESS_BACKGROUND_LOCATION"
            com.incognia.internal.CnH r15 = com.incognia.internal.CnH.f35271b     // Catch: java.lang.Throwable -> Lf
            r3 = 2
            r4 = 29
            boolean r3 = com.incognia.internal.CnH.b(r15, r4, r7, r3)     // Catch: java.lang.Throwable -> Lf
            if (r3 == 0) goto L6c
            boolean r0 = r13.b(r14)     // Catch: java.lang.Throwable -> Lf
        L6a:
            r7 = r0
            goto L73
        L6c:
            if (r0 == 0) goto L73
            boolean r0 = r0.contains(r14)     // Catch: java.lang.Throwable -> Lf
            goto L6a
        L73:
            com.incognia.internal.KDK r0 = r1.f37856W     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = "android.permission.READ_PHONE_STATE"
            boolean r0 = r0.b(r3)     // Catch: java.lang.Throwable -> Lf
            r8.getClass()     // Catch: java.lang.Throwable -> Lf
            if (r11 == 0) goto L83
            r3 = 1
            goto L84
        L83:
            r3 = r5
        L84:
            if (r12 == 0) goto L89
            r5 = 2
            long r3 = r3 | r5
        L89:
            if (r7 == 0) goto L8e
            r5 = 4
            long r3 = r3 | r5
        L8e:
            if (r0 == 0) goto L93
            r5 = 8
            long r3 = r3 | r5
        L93:
            r2.<init>(r9, r3)     // Catch: java.lang.Throwable -> Lf
            com.incognia.internal.CSC r0 = new com.incognia.internal.CSC     // Catch: java.lang.Throwable -> Lf
            kotlin.Lazy r3 = r1.f37858f9     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> Lf
            r0.<init>(r3, r2)     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r0 = kotlin.Result.m66constructorimpl(r0)     // Catch: java.lang.Throwable -> Lf
        La7:
            r2 = r18
            goto Lb5
        Laa:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m66constructorimpl(r0)
            goto La7
        Lb5:
            com.incognia.internal.Bo7.b(r0, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.pKZ.b(com.incognia.internal.yE, com.incognia.internal.WA):void");
    }
}
