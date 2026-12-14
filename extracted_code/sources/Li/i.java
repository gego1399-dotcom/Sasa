package Li;

import java.util.LinkedHashMap;
import xl.AbstractC5236d;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC5236d f9879a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9880b = new LinkedHashMap();

    public i(AbstractC5236d abstractC5236d) {
        this.f9879a = abstractC5236d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bb, code lost:
    
        if (io.ktor.utils.io.J.s(r1, r0, r0.length, r6) != r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(Li.i r12, gl.InterfaceC3447i r13, kotlinx.serialization.KSerializer r14, java.nio.charset.Charset r15, io.ktor.utils.io.G r16, Cj.c r17) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Li.i.a(Li.i, gl.i, kotlinx.serialization.KSerializer, java.nio.charset.Charset, io.ktor.utils.io.G, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.nio.charset.Charset r11, Qi.a r12, io.ktor.utils.io.InterfaceC3796t r13, Cj.c r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof Li.e
            if (r0 == 0) goto L13
            r0 = r14
            Li.e r0 = (Li.e) r0
            int r1 = r0.f9863l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9863l = r1
            goto L18
        L13:
            Li.e r0 = new Li.e
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f9861j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9863l
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r14)     // Catch: java.lang.Throwable -> L29
            return r14
        L29:
            r0 = move-exception
            r11 = r0
            goto L69
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            kotlin.ResultKt.a(r14)
            java.nio.charset.Charset r14 = kotlin.text.a.f50919a
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r14)
            r8 = 0
            if (r11 == 0) goto L81
            Rj.d r11 = r12.f12948a
            java.lang.Class<al.k> r14 = al.k.class
            kotlin.jvm.internal.x r2 = kotlin.jvm.internal.w.f50902a
            Rj.d r14 = r2.b(r14)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r14)
            if (r11 != 0) goto L51
            goto L81
        L51:
            xl.d r7 = r10.f9879a     // Catch: java.lang.Throwable -> L29
            r0.f9863l = r3     // Catch: java.lang.Throwable -> L29
            kl.e r11 = dl.W.f42970a     // Catch: java.lang.Throwable -> L29
            kl.d r11 = kl.ExecutorC4060d.f50774b     // Catch: java.lang.Throwable -> L29
            Li.b r4 = new Li.b     // Catch: java.lang.Throwable -> L29
            r9 = 0
            r6 = r12
            r5 = r13
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r11 = dl.J.C(r11, r4, r0)     // Catch: java.lang.Throwable -> L29
            if (r11 != r1) goto L68
            return r1
        L68:
            return r11
        L69:
            Ji.g r12 = new Ji.g
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Illegal input: "
            r13.<init>(r14)
            java.lang.String r14 = r11.getMessage()
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13, r11)
            throw r12
        L81:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Li.i.b(java.nio.charset.Charset, Qi.a, io.ktor.utils.io.t, Cj.c):java.lang.Object");
    }
}
