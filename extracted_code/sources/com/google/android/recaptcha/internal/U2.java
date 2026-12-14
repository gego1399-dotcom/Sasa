package com.google.android.recaptcha.internal;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class U2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C2590y1 f32045j;

    /* renamed from: k, reason: collision with root package name */
    public Iterator f32046k;

    /* renamed from: l, reason: collision with root package name */
    public C2584x4 f32047l;
    public int m;
    public final /* synthetic */ C2554u1 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ O2 f32048o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C2584x4 f32049p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2(C2554u1 c2554u1, O2 o22, C2584x4 c2584x4, Continuation continuation) {
        super(2, continuation);
        this.n = c2554u1;
        this.f32048o = o22;
        this.f32049p = c2584x4;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new U2(this.n, this.f32048o, this.f32049p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((U2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x00bf -> B:5:0x0077). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32796v
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32727B0
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r9.m
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L23
            if (r3 == r5) goto L18
            java.util.Iterator r0 = r9.f32046k
            com.google.android.recaptcha.internal.y1 r1 = r9.f32045j
            kotlin.ResultKt.a(r10)
            goto L77
        L18:
            com.google.android.recaptcha.internal.x4 r0 = r9.f32047l
            java.util.Iterator r1 = r9.f32046k
            com.google.android.recaptcha.internal.y1 r3 = r9.f32045j
            kotlin.ResultKt.a(r10)
            goto Lae
        L23:
            kotlin.ResultKt.a(r10)
            com.google.android.recaptcha.internal.u1 r10 = r9.n
            boolean r3 = r10.y()
            r6 = 12
            if (r3 != 0) goto L44
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            com.google.android.recaptcha.internal.y3 r10 = new com.google.android.recaptcha.internal.y3
            r10.<init>(r1, r0, r4, r6)
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m66constructorimpl(r10)
            kotlin.Result r10 = kotlin.Result.m65boximpl(r10)
            return r10
        L44:
            com.google.android.recaptcha.internal.y1 r10 = r10.z()
            com.google.android.recaptcha.internal.E r3 = r10.w()
            int r3 = r3.s()
            if (r3 != 0) goto L66
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            com.google.android.recaptcha.internal.y3 r10 = new com.google.android.recaptcha.internal.y3
            r10.<init>(r1, r0, r4, r6)
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m66constructorimpl(r10)
            kotlin.Result r10 = kotlin.Result.m65boximpl(r10)
            return r10
        L66:
            com.google.android.recaptcha.internal.E r0 = r10.w()
            com.google.android.recaptcha.internal.O2 r1 = r9.f32048o
            r1.f31885d = r0
            java.lang.Object r0 = r1.f31884c
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = r10
        L77:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto Lc3
            java.lang.Object r10 = r0.next()
            com.google.android.recaptcha.internal.Y2 r10 = (com.google.android.recaptcha.internal.Y2) r10
            r9.f32045j = r1
            r9.f32046k = r0
            com.google.android.recaptcha.internal.x4 r3 = r9.f32049p
            r9.f32047l = r3
            r9.m = r5
            r10.getClass()
            A.F r6 = new A.F
            r7 = 24
            r6.<init>(r10, r1, r4, r7)
            int r10 = r10.b()
            com.google.android.recaptcha.internal.t4 r7 = new com.google.android.recaptcha.internal.t4
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r10)
            r10 = 36
            r7.<init>(r10, r6, r8)
            if (r7 == r2) goto Lc2
            r10 = r1
            r1 = r0
            r0 = r3
            r3 = r10
            r10 = r7
        Lae:
            com.google.android.recaptcha.internal.t4 r10 = (com.google.android.recaptcha.internal.C2548t4) r10
            r9.f32045j = r3
            r9.f32046k = r1
            r9.f32047l = r4
            r6 = 2
            r9.m = r6
            java.lang.Object r10 = r0.a(r10, r9)
            if (r10 == r2) goto Lc2
            r0 = r1
            r1 = r3
            goto L77
        Lc2:
            return r2
        Lc3:
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            java.lang.Object r10 = kotlin.Result.m66constructorimpl(r10)
            kotlin.Result r10 = kotlin.Result.m65boximpl(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.U2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
