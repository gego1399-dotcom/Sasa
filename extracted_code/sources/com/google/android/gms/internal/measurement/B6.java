package com.google.android.gms.internal.measurement;

import md.C4244u;

/* loaded from: classes3.dex */
public final /* synthetic */ class B6 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G6 f29607b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4244u f29608c;

    public /* synthetic */ B6(G6 g62, C4244u c4244u, int i10) {
        this.f29606a = i10;
        this.f29607b = g62;
        this.f29608c = c4244u;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[Catch: CancellationException -> 0x0024, ExecutionException -> 0x0026, TryCatch #4 {CancellationException -> 0x0024, ExecutionException -> 0x0026, blocks: (B:5:0x0009, B:7:0x001f, B:10:0x0031, B:12:0x0042, B:14:0x004e, B:18:0x0060, B:20:0x0064, B:23:0x0028, B:34:0x0087), top: B:4:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[Catch: CancellationException -> 0x0024, ExecutionException -> 0x0026, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0024, ExecutionException -> 0x0026, blocks: (B:5:0x0009, B:7:0x001f, B:10:0x0031, B:12:0x0042, B:14:0x004e, B:18:0x0060, B:20:0x0064, B:23:0x0028, B:34:0x0087), top: B:4:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            int r0 = r6.f29606a
            switch(r0) {
                case 0: goto Laf;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.G6 r0 = r6.f29607b
            md.u r1 = r6.f29608c
            java.lang.Object r1 = md.M.a(r1)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            com.google.android.gms.internal.measurement.e7 r1 = (com.google.android.gms.internal.measurement.C2162e7) r1     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            com.google.android.gms.internal.measurement.b7 r2 = new com.google.android.gms.internal.measurement.b7     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            r3 = 6
            r4 = 2
            r2.<init>(r3, r4)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            Kl.e r3 = new Kl.e     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            r3.<init>(r1, r2)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            boolean r2 = r0.f29695e     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            if (r2 != 0) goto L28
            Kl.e r4 = r0.f29691a     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            if (r4 != 0) goto L31
            goto L28
        L24:
            r1 = move-exception
            goto L88
        L26:
            r1 = move-exception
            goto L88
        L28:
            monitor-enter(r0)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            if (r2 != 0) goto L54
            Kl.e r4 = r0.f29691a     // Catch: java.lang.Throwable -> L52
            if (r4 != 0) goto L30
            goto L54
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
        L31:
            java.lang.Object r2 = r4.f9294d     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            hd.q0 r2 = (hd.q0) r2     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            java.lang.Object r3 = r3.f9294d     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            hd.q0 r3 = (hd.q0) r3     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            r2.getClass()     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            boolean r2 = hd.AbstractC3588u.f(r3, r2)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            if (r2 != 0) goto L60
            com.google.android.gms.internal.measurement.z5 r1 = r0.f29692b     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            gd.s r1 = r1.f30526e     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            java.lang.Object r1 = r1.get()     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            com.google.android.gms.internal.measurement.X6 r1 = (com.google.android.gms.internal.measurement.X6) r1     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            if (r1 == 0) goto Lae
            r1.b()     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            goto Lae
        L52:
            r1 = move-exception
            goto L86
        L54:
            r0.f29691a = r3     // Catch: java.lang.Throwable -> L52
            com.google.android.gms.internal.measurement.E0 r2 = r0.f29697g     // Catch: java.lang.Throwable -> L52
            java.lang.Object r2 = r2.f29642a     // Catch: java.lang.Throwable -> L52
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2     // Catch: java.lang.Throwable -> L52
            r2.incrementAndGet()     // Catch: java.lang.Throwable -> L52
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
        L60:
            boolean r2 = r0.f29695e     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            if (r2 == 0) goto Lae
            com.google.android.gms.internal.measurement.z5 r2 = r0.f29692b     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            gd.s r3 = r2.f30525d     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            java.lang.Object r3 = r3.get()     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            com.google.android.gms.internal.measurement.U5 r3 = (com.google.android.gms.internal.measurement.U5) r3     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            java.lang.String r1 = r1.s()     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            md.a r1 = r3.b(r1)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            com.google.android.gms.internal.measurement.D6 r4 = new com.google.android.gms.internal.measurement.D6     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            r5 = 0
            r4.<init>(r5, r0)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            md.U r2 = r2.a()     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            md.AbstractRunnableC4227c.p(r1, r3, r4, r2)     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
            goto Lae
        L86:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            throw r1     // Catch: java.util.concurrent.CancellationException -> L24 java.util.concurrent.ExecutionException -> L26
        L88:
            java.lang.Throwable r2 = r1.getCause()
            boolean r2 = r2 instanceof java.lang.SecurityException
            if (r2 != 0) goto Lae
            java.lang.String r0 = r0.f29693c
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 64
            r3.<init>(r2)
            java.lang.String r2 = "Unable to update local snapshot for "
            java.lang.String r4 = ", may result in stale flags."
            java.lang.String r0 = Rh.C.u(r3, r2, r0, r4)
            java.lang.String r2 = "FlagStore"
            android.util.Log.w(r2, r0, r1)
        Lae:
            return
        Laf:
            com.google.android.gms.internal.measurement.G6 r0 = r6.f29607b
            md.u r1 = r6.f29608c
            md.M.a(r1)     // Catch: java.lang.Exception -> Lb7
            goto Ld6
        Lb7:
            r1 = move-exception
            java.lang.String r0 = r0.f29693c
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 73
            r3.<init>(r2)
            java.lang.String r2 = "Failed to store account on flag read for: "
            java.lang.String r4 = " which may lead to stale flags."
            java.lang.String r0 = Rh.C.u(r3, r2, r0, r4)
            java.lang.String r2 = "FlagStore"
            android.util.Log.w(r2, r0, r1)
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.B6.run():void");
    }
}
