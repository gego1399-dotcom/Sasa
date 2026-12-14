package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class TI9 {

    /* renamed from: W, reason: collision with root package name */
    public final FW f36445W;

    /* renamed from: b, reason: collision with root package name */
    public final Vl f36446b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f36447f9 = LazyKt.lazy(new qHY(this));

    public TI9(Vl vl2, FW fw) {
        this.f36446b = vl2;
        this.f36445W = fw;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:2|3)|(7:(6:5|6|(1:8)|9|10|11)|24|25|(1:27)|29|30|(3:(1:36)|(0)|(0)))|12|13|14|(1:16)(1:48)|18|19|(1:21)(1:45)|22) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r8 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        return new com.incognia.internal.fKN(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        r8.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008f, code lost:
    
        if (r8 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0089, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0088, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #2 {all -> 0x0088, blocks: (B:14:0x004a, B:16:0x0055), top: B:13:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[Catch: all -> 0x0089, TryCatch #3 {all -> 0x0089, blocks: (B:19:0x005b, B:21:0x0061, B:22:0x0067), top: B:18:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #5 {all -> 0x008a, blocks: (B:25:0x006d, B:27:0x0073), top: B:24:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.incognia.internal.fKN b(com.incognia.internal.TI9 r8) {
        /*
            com.incognia.internal.FW r0 = r8.f36445W
            kotlin.Lazy r1 = com.incognia.internal.wGk.igw
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r0.getClass()
            r0 = 0
            r2 = 512(0x200, float:7.175E-43)
            r3 = 0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L39
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L39
            java.io.FileReader r6 = new java.io.FileReader     // Catch: java.lang.Throwable -> L39
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L39
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L39
            java.lang.String r1 = r5.readLine()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L31
            int r6 = r1.length()     // Catch: java.lang.Throwable -> L3a
            int r6 = java.lang.Math.min(r6, r2)     // Catch: java.lang.Throwable -> L3a
            r4.append(r1, r0, r6)     // Catch: java.lang.Throwable -> L3a
        L31:
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L3a
            r5.close()     // Catch: java.lang.Throwable -> L40
            goto L40
        L39:
            r5 = r3
        L3a:
            if (r5 == 0) goto L3f
            r5.close()     // Catch: java.lang.Throwable -> L3f
        L3f:
            r1 = r3
        L40:
            com.incognia.internal.Vl r8 = r8.f36446b
            kotlin.Lazy r4 = com.incognia.internal.wGk.mC
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88
            r5.<init>()     // Catch: java.lang.Throwable -> L88
            java.lang.Runtime r8 = r8.b()     // Catch: java.lang.Throwable -> L88
            if (r8 == 0) goto L5a
            java.lang.Process r8 = r8.exec(r4)     // Catch: java.lang.Throwable -> L88
            goto L5b
        L5a:
            r8 = r3
        L5b:
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L89
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L89
            if (r8 == 0) goto L66
            java.io.InputStream r7 = r8.getInputStream()     // Catch: java.lang.Throwable -> L89
            goto L67
        L66:
            r7 = r3
        L67:
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L89
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L89
            java.lang.String r6 = r4.readLine()     // Catch: java.lang.Throwable -> L8a
            if (r6 == 0) goto L82
            int r7 = r6.length()     // Catch: java.lang.Throwable -> L8a
            int r2 = java.lang.Math.min(r7, r2)     // Catch: java.lang.Throwable -> L8a
            r5.append(r6, r0, r2)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L8a
        L82:
            r4.close()     // Catch: java.lang.Throwable -> L85
        L85:
            if (r8 == 0) goto L94
            goto L91
        L88:
            r8 = r3
        L89:
            r4 = r3
        L8a:
            if (r4 == 0) goto L8f
            r4.close()     // Catch: java.lang.Throwable -> L8f
        L8f:
            if (r8 == 0) goto L94
        L91:
            r8.destroy()
        L94:
            com.incognia.internal.fKN r8 = new com.incognia.internal.fKN
            r8.<init>(r1, r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.TI9.b(com.incognia.internal.TI9):com.incognia.internal.fKN");
    }
}
