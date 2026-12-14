package com.incognia.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Ppm extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k8E f36240b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ppm(k8E k8e) {
        super(0);
        this.f36240b = k8e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        if (com.incognia.internal.eSs.f37155b.get() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        android.util.Log.w("Incognia", "GooglePlayServices access error. Did you add the dependency?");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
    
        if (com.incognia.internal.eSs.f37155b.get() == false) goto L38;
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r7 = this;
            java.lang.String r0 = "Incognia"
            java.lang.Class<com.incognia.internal.k8E> r1 = com.incognia.internal.k8E.class
            java.lang.String r1 = r1.getName()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            android.os.Looper r3 = android.os.Looper.myLooper()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto Lab
            r1 = 0
            com.incognia.internal.k8E r2 = r7.f36240b     // Catch: java.lang.Throwable -> L99
            java.lang.String r3 = "com.google.android.gms.common.GoogleApiAvailability"
            boolean r2 = com.incognia.internal.k8E.b(r2, r3)     // Catch: java.lang.Throwable -> L99
            r3 = 1
            if (r2 == 0) goto L36
            com.google.android.gms.common.GoogleApiAvailability r2 = com.google.android.gms.common.GoogleApiAvailability.getInstance()     // Catch: java.lang.Throwable -> L99
            com.incognia.internal.k8E r4 = r7.f36240b     // Catch: java.lang.Throwable -> L99
            android.content.Context r4 = r4.f37533b     // Catch: java.lang.Throwable -> L99
            int r2 = r2.isGooglePlayServicesAvailable(r4)     // Catch: java.lang.Throwable -> L99
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L99
            if (r2 != 0) goto L37
            r1 = r3
            goto L37
        L36:
            r4 = 0
        L37:
            if (r1 != 0) goto La6
            if (r4 == 0) goto L90
            com.incognia.internal.k8E r2 = r7.f36240b
            java.util.concurrent.atomic.AtomicBoolean r5 = com.incognia.internal.eSs.f37155b
            boolean r5 = r5.get()
            if (r5 == 0) goto La6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "GooglePlayServices access error. \n                        |Google Play Services is available returned error code: \n                        |"
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r6 = " ("
            r5.append(r6)
            int r4 = r4.intValue()
            r2.getClass()
            if (r4 == r3) goto L7a
            r2 = 2
            if (r4 == r2) goto L77
            r2 = 3
            if (r4 == r2) goto L74
            r2 = 9
            if (r4 == r2) goto L71
            r2 = 18
            if (r4 == r2) goto L6e
            java.lang.String r2 = "Unknown Code"
            goto L7c
        L6e:
            java.lang.String r2 = "Service Updating"
            goto L7c
        L71:
            java.lang.String r2 = "Service Invalid"
            goto L7c
        L74:
            java.lang.String r2 = "Service Disabled"
            goto L7c
        L77:
            java.lang.String r2 = "Service Version Update Required"
            goto L7c
        L7a:
            java.lang.String r2 = "Service Missing"
        L7c:
            r5.append(r2)
            r2 = 41
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            java.lang.String r2 = kotlin.text.l.Z0(r2)
            android.util.Log.w(r0, r2)
            goto La6
        L90:
            java.util.concurrent.atomic.AtomicBoolean r2 = com.incognia.internal.eSs.f37155b
            boolean r2 = r2.get()
            if (r2 == 0) goto La6
            goto La1
        L99:
            java.util.concurrent.atomic.AtomicBoolean r2 = com.incognia.internal.eSs.f37155b
            boolean r2 = r2.get()
            if (r2 == 0) goto La6
        La1:
            java.lang.String r2 = "GooglePlayServices access error. Did you add the dependency?"
            android.util.Log.w(r0, r2)
        La6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        Lab:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r2 = "["
            java.lang.String r3 = "]: You can't execute this operation on the UI Thread"
            java.lang.String r1 = A.B.m(r2, r1, r3)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Ppm.invoke():java.lang.Object");
    }
}
