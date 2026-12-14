package b2;

/* loaded from: classes.dex */
public final class m0 implements Aj.j {

    /* renamed from: a, reason: collision with root package name */
    public static final m0 f22773a = new m0();

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0074 -> B:10:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(java.io.FileOutputStream r12, Cj.c r13) {
        /*
            boolean r0 = r13 instanceof b2.T
            if (r0 == 0) goto L13
            r0 = r13
            b2.T r0 = (b2.T) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            b2.T r0 = new b2.T
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f22692l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            long r4 = r0.f22691k
            java.io.FileOutputStream r12 = r0.f22690j
            kotlin.ResultKt.a(r13)
            r13 = r0
            goto L77
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            kotlin.ResultKt.a(r13)
            r4 = 10
            r13 = r0
        L3c:
            r6 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
        */
        //  java.lang.String r2 = "lockFileStream.getChanne…LUE, /* shared= */ false)"
        /*
            if (r0 > 0) goto L7c
            java.nio.channels.FileChannel r6 = r12.getChannel()     // Catch: java.io.IOException -> L5a
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = 0
            r7 = 0
            java.nio.channels.FileLock r0 = r6.lock(r7, r9, r11)     // Catch: java.io.IOException -> L5a
            kotlin.jvm.internal.Intrinsics.c(r0, r2)     // Catch: java.io.IOException -> L5a
            r1 = r0
            goto L8f
        L5a:
            r0 = move-exception
            java.lang.String r2 = r0.getMessage()
            if (r2 == 0) goto L7b
            java.lang.String r6 = "Resource deadlock would occur"
            r7 = 0
            boolean r2 = kotlin.text.StringsKt.w1(r2, r6, r7)
            if (r2 != r3) goto L7b
            r13.f22690j = r12
            r13.f22691k = r4
            r13.m = r3
            java.lang.Object r0 = dl.J.l(r4, r13)
            if (r0 != r1) goto L77
            goto L8f
        L77:
            r0 = 2
            long r6 = (long) r0
            long r4 = r4 * r6
            goto L3c
        L7b:
            throw r0
        L7c:
            java.nio.channels.FileChannel r6 = r12.getChannel()
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = 0
            r7 = 0
            java.nio.channels.FileLock r1 = r6.lock(r7, r9, r11)
            kotlin.jvm.internal.Intrinsics.c(r1, r2)
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.m0.a(java.io.FileOutputStream, Cj.c):java.lang.Object");
    }
}
