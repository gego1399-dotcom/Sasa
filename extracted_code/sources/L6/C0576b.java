package L6;

/* renamed from: L6.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0576b implements C6.l {

    /* renamed from: b, reason: collision with root package name */
    public static final C6.h f9740b = C6.h.b(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* renamed from: c, reason: collision with root package name */
    public static final C6.h f9741c = new C6.h("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, C6.h.f2626e);

    /* renamed from: a, reason: collision with root package name */
    public final F6.f f9742a;

    public C0576b(F6.f fVar) {
        this.f9742a = fVar;
    }

    @Override // C6.l
    public final int b(C6.i iVar) {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    @Override // C6.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f(java.lang.Object r7, java.io.File r8, C6.i r9) {
        /*
            r6 = this;
            E6.E r7 = (E6.E) r7
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r7 = r7.get()
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            C6.h r1 = L6.C0576b.f9741c
            java.lang.Object r2 = r9.c(r1)
            android.graphics.Bitmap$CompressFormat r2 = (android.graphics.Bitmap.CompressFormat) r2
            if (r2 == 0) goto L15
            goto L20
        L15:
            boolean r2 = r7.hasAlpha()
            if (r2 == 0) goto L1e
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG
            goto L20
        L1e:
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG
        L20:
            r7.getWidth()
            r7.getHeight()
            int r3 = Y6.i.f18676a
            android.os.SystemClock.elapsedRealtimeNanos()
            C6.h r3 = L6.C0576b.f9740b
            java.lang.Object r3 = r9.c(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r4 = 0
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5d
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5d
            F6.f r8 = r6.f9742a
            if (r8 == 0) goto L4c
            com.bumptech.glide.load.data.c r4 = new com.bumptech.glide.load.data.c     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a
            r4.<init>(r5, r8)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L4a
            goto L4d
        L47:
            r7 = move-exception
            r4 = r5
            goto L82
        L4a:
            r4 = r5
            goto L5d
        L4c:
            r4 = r5
        L4d:
            r7.compress(r2, r3, r4)     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5d
            r4.close()     // Catch: java.lang.Throwable -> L5b java.io.IOException -> L5d
            r4.close()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            goto L59
        L57:
            r7 = move-exception
            goto L88
        L59:
            r8 = 1
            goto L67
        L5b:
            r7 = move-exception
            goto L82
        L5d:
            r8 = 3
            android.util.Log.isLoggable(r0, r8)     // Catch: java.lang.Throwable -> L5b
            if (r4 == 0) goto L66
            r4.close()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L66
        L66:
            r8 = 0
        L67:
            r3 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r3)
            if (r0 == 0) goto L81
            java.util.Objects.toString(r2)
            Y6.m.c(r7)
            android.os.SystemClock.elapsedRealtimeNanos()
            java.lang.Object r9 = r9.c(r1)
            java.util.Objects.toString(r9)
            r7.hasAlpha()
        L81:
            return r8
        L82:
            if (r4 == 0) goto L89
            r4.close()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L89
            goto L89
        L88:
            throw r7
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: L6.C0576b.f(java.lang.Object, java.io.File, C6.i):boolean");
    }
}
