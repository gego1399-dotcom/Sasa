package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public final class M0 extends Y {
    private static final M0 zzb;
    private Z zzd = C2088v0.f29466d;

    static {
        M0 m02 = new M0();
        zzb = m02;
        Y.e(m02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0044, code lost:
    
        if (r7 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.auth.M0 j(byte[] r7) {
        /*
            com.google.android.gms.internal.auth.M0 r0 = com.google.android.gms.internal.auth.M0.zzb
            int r5 = r7.length
            com.google.android.gms.internal.auth.U r1 = com.google.android.gms.internal.auth.U.f29388a
            com.google.android.gms.internal.auth.Y r2 = r0.b()
            com.google.android.gms.internal.auth.u0 r0 = com.google.android.gms.internal.auth.C2086u0.f29455c     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            com.google.android.gms.internal.auth.x0 r3 = r0.a(r3)     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            com.google.android.gms.internal.auth.P r6 = new com.google.android.gms.internal.auth.P     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            r6.<init>()     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            r1.getClass()     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            r4 = 0
            r1 = r3
            r3 = r7
            r1.d(r2, r3, r4, r5, r6)     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            r1.a(r2)     // Catch: java.lang.IndexOutOfBoundsException -> L5a java.io.IOException -> L5f com.google.android.gms.internal.auth.z0 -> L7a com.google.android.gms.internal.auth.C2051c0 -> L86
            r7 = 1
            java.lang.Object r1 = r2.h(r7)
            java.lang.Byte r1 = (java.lang.Byte) r1
            byte r1 = r1.byteValue()
            if (r1 != r7) goto L32
            goto L46
        L32:
            if (r1 == 0) goto L49
            java.lang.Class r7 = r2.getClass()
            com.google.android.gms.internal.auth.x0 r7 = r0.a(r7)
            boolean r7 = r7.g(r2)
            r0 = 2
            r2.h(r0)
            if (r7 == 0) goto L49
        L46:
            com.google.android.gms.internal.auth.M0 r2 = (com.google.android.gms.internal.auth.M0) r2
            return r2
        L49:
            com.google.android.gms.internal.auth.z0 r7 = new com.google.android.gms.internal.auth.z0
            java.lang.String r0 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing)."
            r7.<init>(r0)
            com.google.android.gms.internal.auth.c0 r0 = new com.google.android.gms.internal.auth.c0
            java.lang.String r7 = r7.getMessage()
            r0.<init>(r7)
            throw r0
        L5a:
            com.google.android.gms.internal.auth.c0 r7 = com.google.android.gms.internal.auth.C2051c0.c()
            throw r7
        L5f:
            r0 = move-exception
            r7 = r0
            java.lang.Throwable r0 = r7.getCause()
            boolean r0 = r0 instanceof com.google.android.gms.internal.auth.C2051c0
            if (r0 == 0) goto L70
            java.lang.Throwable r7 = r7.getCause()
            com.google.android.gms.internal.auth.c0 r7 = (com.google.android.gms.internal.auth.C2051c0) r7
            throw r7
        L70:
            com.google.android.gms.internal.auth.c0 r0 = new com.google.android.gms.internal.auth.c0
            java.lang.String r1 = r7.getMessage()
            r0.<init>(r1, r7)
            throw r0
        L7a:
            r0 = move-exception
            r7 = r0
            com.google.android.gms.internal.auth.c0 r0 = new com.google.android.gms.internal.auth.c0
            java.lang.String r7 = r7.getMessage()
            r0.<init>(r7)
            throw r0
        L86:
            r0 = move-exception
            r7 = r0
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.M0.j(byte[]):com.google.android.gms.internal.auth.M0");
    }

    @Override // com.google.android.gms.internal.auth.Y
    public final Object h(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C2090w0(zzb, new Object[]{"zzd"});
        }
        if (i11 == 3) {
            return new M0();
        }
        if (i11 == 4) {
            return new L0();
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final Z k() {
        return this.zzd;
    }
}
