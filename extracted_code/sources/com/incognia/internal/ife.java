package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class ife implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37421W = LazyKt.lazy(VXC.f36572b);

    /* renamed from: b, reason: collision with root package name */
    public final G5G f37422b;

    public ife(G5G g5g) {
        this.f37422b = g5g;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37421W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:0|(5:1|2|3|4|5)|(27:7|8|9|10|(23:12|13|14|15|16|(18:18|19|20|21|22|(13:24|25|26|27|28|29|30|31|32|33|34|35|36)|46|26|27|28|29|30|31|32|33|34|35|36)|50|20|21|22|(0)|46|26|27|28|29|30|31|32|33|34|35|36)|54|14|15|16|(0)|50|20|21|22|(0)|46|26|27|28|29|30|31|32|33|34|35|36)|58|8|9|10|(0)|54|14|15|16|(0)|50|20|21|22|(0)|46|26|27|28|29|30|31|32|33|34|35|36) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        r8.f35546W.b(r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0081, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
    
        r7.f35546W.b(r0, r6);
        r7 = r6;
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x006b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x006c, code lost:
    
        r6.f35546W.b(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x004f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0050, code lost:
    
        r5.f35546W.b(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0033, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0034, code lost:
    
        r4.f35546W.b(r0, false);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:10:0x0024, B:12:0x002c), top: B:9:0x0024, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #6 {all -> 0x004f, blocks: (B:16:0x0040, B:18:0x0048), top: B:15:0x0040, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #4 {all -> 0x006b, blocks: (B:22:0x005c, B:24:0x0064), top: B:21:0x005c, outer: #5 }] */
    @Override // com.incognia.internal.P0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.yE r10, com.incognia.internal.WA r11) {
        /*
            r9 = this;
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            com.incognia.internal.Ye8 r1 = new com.incognia.internal.Ye8     // Catch: java.lang.Throwable -> Lbd
            com.incognia.internal.G5G r10 = r9.f37422b     // Catch: java.lang.Throwable -> Lbd
            r10.getClass()     // Catch: java.lang.Throwable -> Lbd
            r2 = 0
            r3 = 0
            android.telephony.TelephonyManager r0 = r10.PqK     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = r0.getSimOperatorName()     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1e
            java.util.ArrayList r10 = com.incognia.internal.RnB.b(r0)     // Catch: java.lang.Throwable -> L18
            goto L1f
        L18:
            r0 = move-exception
            com.incognia.internal.L8H r10 = r10.f35546W     // Catch: java.lang.Throwable -> Lbd
            r10.b(r0, r3)     // Catch: java.lang.Throwable -> Lbd
        L1e:
            r10 = r2
        L1f:
            com.incognia.internal.G5G r4 = r9.f37422b     // Catch: java.lang.Throwable -> Lbd
            r4.getClass()     // Catch: java.lang.Throwable -> Lbd
            android.telephony.TelephonyManager r0 = r4.PqK     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = r0.getNetworkOperatorName()     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L39
            java.util.ArrayList r0 = com.incognia.internal.RnB.b(r0)     // Catch: java.lang.Throwable -> L33
            r4 = r3
            r3 = r0
            goto L3b
        L33:
            r0 = move-exception
            com.incognia.internal.L8H r4 = r4.f35546W     // Catch: java.lang.Throwable -> Lbd
            r4.b(r0, r3)     // Catch: java.lang.Throwable -> Lbd
        L39:
            r4 = r3
            r3 = r2
        L3b:
            com.incognia.internal.G5G r5 = r9.f37422b     // Catch: java.lang.Throwable -> Lbd
            r5.getClass()     // Catch: java.lang.Throwable -> Lbd
            android.telephony.TelephonyManager r0 = r5.PqK     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = r0.getSimCountryIso()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L55
            java.util.ArrayList r0 = com.incognia.internal.RnB.b(r0)     // Catch: java.lang.Throwable -> L4f
            r5 = r4
            r4 = r0
            goto L57
        L4f:
            r0 = move-exception
            com.incognia.internal.L8H r5 = r5.f35546W     // Catch: java.lang.Throwable -> Lbd
            r5.b(r0, r4)     // Catch: java.lang.Throwable -> Lbd
        L55:
            r5 = r4
            r4 = r2
        L57:
            com.incognia.internal.G5G r6 = r9.f37422b     // Catch: java.lang.Throwable -> Lbd
            r6.getClass()     // Catch: java.lang.Throwable -> Lbd
            android.telephony.TelephonyManager r0 = r6.PqK     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = r0.getNetworkCountryIso()     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L71
            java.util.ArrayList r0 = com.incognia.internal.RnB.b(r0)     // Catch: java.lang.Throwable -> L6b
            r6 = r5
            r5 = r0
            goto L73
        L6b:
            r0 = move-exception
            com.incognia.internal.L8H r6 = r6.f35546W     // Catch: java.lang.Throwable -> Lbd
            r6.b(r0, r5)     // Catch: java.lang.Throwable -> Lbd
        L71:
            r6 = r5
            r5 = r2
        L73:
            com.incognia.internal.G5G r7 = r9.f37422b     // Catch: java.lang.Throwable -> Lbd
            r7.getClass()     // Catch: java.lang.Throwable -> Lbd
            android.telephony.TelephonyManager r0 = r7.PqK     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = r0.getNetworkOperator()     // Catch: java.lang.Throwable -> L81
            r7 = r6
            r6 = r0
            goto L89
        L81:
            r0 = move-exception
            com.incognia.internal.L8H r7 = r7.f35546W     // Catch: java.lang.Throwable -> Lbd
            r7.b(r0, r6)     // Catch: java.lang.Throwable -> Lbd
            r7 = r6
            r6 = r2
        L89:
            com.incognia.internal.G5G r8 = r9.f37422b     // Catch: java.lang.Throwable -> Lbd
            r8.getClass()     // Catch: java.lang.Throwable -> Lbd
            android.telephony.TelephonyManager r0 = r8.PqK     // Catch: java.lang.Throwable -> L9a
            int r0 = r0.getPhoneType()     // Catch: java.lang.Throwable -> L9a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L9a
        L98:
            r7 = r2
            goto La1
        L9a:
            r0 = move-exception
            com.incognia.internal.L8H r8 = r8.f35546W     // Catch: java.lang.Throwable -> Lbd
            r8.b(r0, r7)     // Catch: java.lang.Throwable -> Lbd
            goto L98
        La1:
            com.incognia.internal.G5G r0 = r9.f37422b     // Catch: java.lang.Throwable -> Lbd
            java.lang.Integer r8 = r0.gmP()     // Catch: java.lang.Throwable -> Lbd
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lbd
            com.incognia.internal.EyM r10 = new com.incognia.internal.EyM     // Catch: java.lang.Throwable -> Lbd
            kotlin.Lazy r0 = com.incognia.internal.wGk.f38545s     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lbd
            r10.<init>(r0, r1)     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = kotlin.Result.m66constructorimpl(r10)     // Catch: java.lang.Throwable -> Lbd
            goto Lc9
        Lbd:
            r0 = move-exception
            r10 = r0
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m66constructorimpl(r10)
        Lc9:
            com.incognia.internal.Bo7.b(r10, r11)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.ife.b(com.incognia.internal.yE, com.incognia.internal.WA):void");
    }
}
