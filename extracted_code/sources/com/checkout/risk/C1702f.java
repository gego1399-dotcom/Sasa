package com.checkout.risk;

import Em.X;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.checkout.risk.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1702f {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1697a f26605a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26606b;

    /* renamed from: c, reason: collision with root package name */
    public final A f26607c;

    public C1702f(E e10) {
        String baseUrl = e10.f26589d;
        Intrinsics.d(baseUrl, "baseUrl");
        Ul.b bVar = new Ul.b();
        bVar.f16413c = 4;
        Gl.z zVar = new Gl.z();
        zVar.a(bVar);
        zVar.b(5L, TimeUnit.SECONDS);
        Gl.A a2 = new Gl.A(zVar);
        X x10 = new X(0);
        x10.e(baseUrl.concat("/"));
        x10.a(new Fm.a(new com.google.gson.i()));
        x10.f4418b = a2;
        Object b7 = x10.f().b(InterfaceC1697a.class);
        Intrinsics.c(b7, "create(...)");
        this.f26605a = (InterfaceC1697a) b7;
        this.f26606b = e10.f26587b;
        this.f26607c = e10.f26591f;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.jvm.functions.Function1 r6, Cj.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.checkout.risk.C1699c
            if (r0 == 0) goto L13
            r0 = r7
            com.checkout.risk.c r0 = (com.checkout.risk.C1699c) r0
            int r1 = r0.f26599l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26599l = r1
            goto L18
        L13:
            com.checkout.risk.c r0 = new com.checkout.risk.c
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f26597j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f26599l
            java.lang.String r3 = "message(...)"
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            goto L43
        L2b:
            r6 = move-exception
            goto L67
        L2d:
            r6 = move-exception
            goto L6d
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.a(r7)
            r0.f26599l = r4     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            java.lang.Object r7 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            if (r7 != r1) goto L43
            return r1
        L43:
            Em.V r7 = (Em.V) r7     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            java.lang.Object r6 = r7.f4412b     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            Gl.I r7 = r7.f4411a     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            boolean r0 = r7.b()     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            if (r0 == 0) goto L57
            if (r6 == 0) goto L57
            com.checkout.risk.o r7 = new com.checkout.risk.o     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            return r7
        L57:
            com.checkout.risk.m r6 = new com.checkout.risk.m     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            java.lang.String r7 = r7.f5854c     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            kotlin.jvm.internal.Intrinsics.c(r7, r3)     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            java.lang.Exception r0 = new java.lang.Exception     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            r0.<init>()     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            r6.<init>(r7, r0)     // Catch: java.lang.Throwable -> L2b Em.r -> L2d
            return r6
        L67:
            com.checkout.risk.n r7 = new com.checkout.risk.n
            r7.<init>(r6)
            goto L77
        L6d:
            com.checkout.risk.m r7 = new com.checkout.risk.m
            java.lang.String r0 = r6.f4457b
            kotlin.jvm.internal.Intrinsics.c(r0, r3)
            r7.<init>(r0, r6)
        L77:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.risk.C1702f.a(kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }
}
