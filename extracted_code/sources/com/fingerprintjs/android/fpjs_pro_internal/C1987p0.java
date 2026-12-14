package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.p0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1987p0 implements InterfaceC1994r0 {

    /* renamed from: a, reason: collision with root package name */
    public static int f28347a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f28348b = 1;

    /* JADX WARN: Code restructure failed: missing block: B:50:0x01e1, code lost:
    
        if (r10 < 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01f6, code lost:
    
        r13 = com.fingerprintjs.android.fpjs_pro_internal.C1987p0.f28347a;
        r14 = (r13 ^ 121) + ((r13 & 121) << 1);
        com.fingerprintjs.android.fpjs_pro_internal.C1987p0.f28348b = r14 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0203, code lost:
    
        if ((r14 % 2) == 0) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0205, code lost:
    
        kotlin.collections.CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0209, code lost:
    
        kotlin.collections.CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x020c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01f4, code lost:
    
        if (r10 < 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0255, code lost:
    
        if (r10 < 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0265, code lost:
    
        kotlin.collections.CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0263, code lost:
    
        if (r10 < 0) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(java.lang.Object[] r18, int r19, int r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 1949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1987p0.a(java.lang.Object[], int, int, int, int, int, int):java.lang.Object");
    }

    public static final /* synthetic */ B1 b() {
        int i10 = f28347a;
        int i11 = (i10 ^ 41) + ((i10 & 41) << 1);
        f28348b = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        B1 b12 = (B1) a(new Object[0], W2.o.l(), 1936051076, -1936051072, W2.o.l(), W2.o.l(), W2.o.l());
        int i12 = f28347a;
        f28348b = ((i12 & 9) + (i12 | 9)) % 128;
        return b12;
    }
}
