package com.fingerprintjs.android.fpjs_pro_internal;

/* loaded from: classes3.dex */
public final class W1 {

    /* renamed from: a, reason: collision with root package name */
    public static int f27826a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f27827b = 1;

    /* JADX WARN: Removed duplicated region for block: B:16:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0115 A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:5:0x0087, B:8:0x00bd, B:10:0x00c3, B:13:0x00d1, B:14:0x00d5, B:17:0x00e6, B:19:0x00ec, B:24:0x0105, B:25:0x0110, B:27:0x0115, B:29:0x011b, B:32:0x012e, B:33:0x0139), top: B:4:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.fingerprintjs.android.fpjs_pro_internal.N14263A23323 a(java.lang.Object[] r8, int r9, int r10, int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.W1.a(java.lang.Object[], int, int, int, int, int, int):com.fingerprintjs.android.fpjs_pro_internal.N14263A23323");
    }

    public static /* synthetic */ N14263A23323 b(W1 w12, String str, String str2) {
        N14263A23323 a2;
        int i10 = f27826a;
        int i11 = (i10 & 27) + (i10 | 27);
        f27827b = i11 % 128;
        if (i11 % 2 == 0) {
            int D8871 = C1983o0.D8871();
            a2 = a(new Object[]{w12, str, str2}, C1983o0.D8871(), C1983o0.D8871(), D8871, -1115580756, 1115580756, C1983o0.D8871());
            int i12 = 11 / 0;
        } else {
            int D88712 = C1983o0.D8871();
            a2 = a(new Object[]{w12, str, str2}, C1983o0.D8871(), C1983o0.D8871(), D88712, -1115580756, 1115580756, C1983o0.D8871());
        }
        int i13 = f27826a;
        int i14 = (i13 ^ 125) + ((i13 & 125) << 1);
        f27827b = i14 % 128;
        if (i14 % 2 != 0) {
            return a2;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b5, code lost:
    
        if (r8 < 24) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bc, code lost:
    
        r12 = (r4 & 43) + (r4 | 43);
        com.fingerprintjs.android.fpjs_pro_internal.W1.f27827b = r12 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c5, code lost:
    
        if ((r12 % 2) == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c7, code lost:
    
        r3 = java.lang.Long.parseLong(kotlin.text.StringsKt.V1(new Qj.g(3, 4, 1), r15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d7, code lost:
    
        if (0 > r3) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dd, code lost:
    
        if (r3 >= 60) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00df, code lost:
    
        r15 = r15.charAt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e3, code lost:
    
        if (r15 != '+') goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e5, code lost:
    
        r15 = com.fingerprintjs.android.fpjs_pro_internal.W1.f27826a;
        com.fingerprintjs.android.fpjs_pro_internal.W1.f27827b = (((r15 | 21) << 1) - (r15 ^ 21)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f5, code lost:
    
        r8 = ((r8 * 60) + r3) * 60000000000L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fd, code lost:
    
        if (r6 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ff, code lost:
    
        r15 = com.fingerprintjs.android.fpjs_pro_internal.W1.f27826a;
        com.fingerprintjs.android.fpjs_pro_internal.W1.f27827b = ((r15 ^ 13) + ((r15 & 13) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0116, code lost:
    
        return new com.fingerprintjs.android.fpjs_pro_internal.component8(java.lang.Long.valueOf(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010c, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f2, code lost:
    
        if (r15 != '-') goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f4, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011c, code lost:
    
        throw new java.lang.Exception();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012a, code lost:
    
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011d, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.W1.f27826a = (com.fingerprintjs.android.fpjs_pro_internal.W1.f27827b + 37) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ba, code lost:
    
        if (r8 < 24) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.fingerprintjs.android.fpjs_pro_internal.N14263A23323 c(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.W1.c(java.lang.String):com.fingerprintjs.android.fpjs_pro_internal.N14263A23323");
    }
}
