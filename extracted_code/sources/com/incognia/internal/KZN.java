package com.incognia.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class KZN {

    /* renamed from: f9, reason: collision with root package name */
    public static final List f35796f9 = CollectionsKt.emptyList();
    public static final List sVU = CollectionsKt.listOf("android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE");

    /* renamed from: W, reason: collision with root package name */
    public final KDK f35797W;

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f35798b;

    public KZN(Ssq ssq, KDK kdk) {
        this.f35798b = ssq;
        this.f35797W = kdk;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() {
        /*
            r7 = this;
            com.incognia.internal.Ssq r0 = r7.f35798b
            java.lang.String r1 = r0.olU
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r1)
            r3 = 0
            if (r2 != 0) goto L10
            boolean r2 = r0.f36422f9
            if (r2 != 0) goto L10
            goto L73
        L10:
            android.content.pm.PackageManager r0 = r0.f36420W     // Catch: java.lang.Throwable -> L73
            r2 = 6
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r2)     // Catch: java.lang.Throwable -> L73
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L73
            r1.<init>()     // Catch: java.lang.Throwable -> L73
            android.content.pm.ActivityInfo[] r2 = r0.activities     // Catch: java.lang.Throwable -> L73
            if (r2 == 0) goto L23
            kotlin.collections.CollectionsKt.x(r1, r2)     // Catch: java.lang.Throwable -> L73
        L23:
            android.content.pm.ServiceInfo[] r2 = r0.services     // Catch: java.lang.Throwable -> L73
            if (r2 == 0) goto L2a
            kotlin.collections.CollectionsKt.x(r1, r2)     // Catch: java.lang.Throwable -> L73
        L2a:
            android.content.pm.ProviderInfo[] r2 = r0.providers     // Catch: java.lang.Throwable -> L73
            if (r2 == 0) goto L31
            kotlin.collections.CollectionsKt.x(r1, r2)     // Catch: java.lang.Throwable -> L73
        L31:
            android.content.pm.ActivityInfo[] r0 = r0.receivers     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L38
            kotlin.collections.CollectionsKt.x(r1, r0)     // Catch: java.lang.Throwable -> L73
        L38:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L73
            r4 = r3
        L42:
            if (r4 >= r2) goto L55
            java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L73
            int r4 = r4 + 1
            r6 = r5
            android.content.pm.ComponentInfo r6 = (android.content.pm.ComponentInfo) r6     // Catch: java.lang.Throwable -> L73
            boolean r6 = r6.enabled     // Catch: java.lang.Throwable -> L73
            if (r6 == 0) goto L42
            r0.add(r5)     // Catch: java.lang.Throwable -> L73
            goto L42
        L55:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L73
            int r2 = kotlin.collections.CollectionsKt.C(r0)     // Catch: java.lang.Throwable -> L73
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L73
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L73
            r4 = r3
        L63:
            if (r4 >= r2) goto L74
            java.lang.Object r5 = r0.get(r4)     // Catch: java.lang.Throwable -> L73
            int r4 = r4 + 1
            android.content.pm.ComponentInfo r5 = (android.content.pm.ComponentInfo) r5     // Catch: java.lang.Throwable -> L73
            java.lang.String r5 = r5.name     // Catch: java.lang.Throwable -> L73
            r1.add(r5)     // Catch: java.lang.Throwable -> L73
            goto L63
        L73:
            r1 = 0
        L74:
            if (r1 == 0) goto L7c
            java.util.List r0 = com.incognia.internal.KZN.f35796f9
            boolean r3 = r1.containsAll(r0)
        L7c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.KZN.b():boolean");
    }
}
