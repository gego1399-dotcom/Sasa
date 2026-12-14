package L;

import Q0.V;
import java.util.ArrayList;

/* renamed from: L.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0562e implements V {

    /* renamed from: a, reason: collision with root package name */
    public boolean f9461a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9462b = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(Cj.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof L.C0561d
            if (r0 == 0) goto L13
            r0 = r7
            L.d r0 = (L.C0561d) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            L.d r0 = new L.d
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f9459k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            java.util.ArrayList r3 = r6.f9462b
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            kotlin.jvm.internal.Ref$ObjectRef r0 = r0.f9458j
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L2d
            goto L63
        L2d:
            r7 = move-exception
            goto L71
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            kotlin.ResultKt.a(r7)
            boolean r7 = r6.f9461a
            if (r7 != 0) goto L7b
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r0.f9458j = r7     // Catch: java.lang.Throwable -> L6d
            r0.m = r4     // Catch: java.lang.Throwable -> L6d
            dl.n r2 = new dl.n     // Catch: java.lang.Throwable -> L6d
            kotlin.coroutines.Continuation r0 = Bj.g.intercepted(r0)     // Catch: java.lang.Throwable -> L6d
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L6d
            r2.s()     // Catch: java.lang.Throwable -> L6d
            r7.f50892a = r2     // Catch: java.lang.Throwable -> L6d
            r3.add(r2)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r2.r()     // Catch: java.lang.Throwable -> L6d
            Bj.h.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L6d
            if (r0 != r1) goto L62
            return r1
        L62:
            r0 = r7
        L63:
            java.lang.Object r7 = r0.f50892a
            java.util.Collection r0 = kotlin.jvm.internal.A.a(r3)
            r0.remove(r7)
            goto L7b
        L6d:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L71:
            java.lang.Object r0 = r0.f50892a
            java.util.Collection r1 = kotlin.jvm.internal.A.a(r3)
            r1.remove(r0)
            throw r7
        L7b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: L.C0562e.h(Cj.c):java.lang.Object");
    }
}
