package com.braze.dispatch;

import Cj.i;
import dl.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class e extends i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public long f24390a;

    /* renamed from: b, reason: collision with root package name */
    public int f24391b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f24392c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f24393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24394e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, long j10, Continuation continuation) {
        super(2, continuation);
        this.f24393d = fVar;
        this.f24394e = j10;
    }

    public static final String a() {
        return "Requesting data flush from automatic sync policy";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f24393d, this.f24394e, continuation);
        eVar.f24392c = obj;
        return eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0063, code lost:
    
        if (dl.J.l(r3, r13) == r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0059  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0063 -> B:6:0x0066). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r13.f24391b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            long r3 = r13.f24390a
            java.lang.Object r1 = r13.f24392c
            dl.G r1 = (dl.G) r1
            kotlin.ResultKt.a(r14)
            goto L66
        L18:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L20:
            long r3 = r13.f24390a
            java.lang.Object r1 = r13.f24392c
            dl.G r1 = (dl.G) r1
            kotlin.ResultKt.a(r14)
            goto L46
        L2a:
            kotlin.ResultKt.a(r14)
            java.lang.Object r14 = r13.f24392c
            r1 = r14
            dl.G r1 = (dl.G) r1
            com.braze.dispatch.f r14 = r13.f24393d
            long r4 = r14.f24401g
            long r6 = r13.f24394e
            r13.f24392c = r1
            r13.f24390a = r4
            r13.f24391b = r3
            java.lang.Object r14 = dl.J.l(r6, r13)
            if (r14 != r0) goto L45
            goto L65
        L45:
            r3 = r4
        L46:
            com.braze.Braze$Companion r14 = com.braze.Braze.INSTANCE
            com.braze.dispatch.f r5 = r13.f24393d
            android.content.Context r5 = r5.f24395a
            com.braze.Braze r14 = r14.getInstance(r5)
            r14.requestImmediateDataFlush()
        L53:
            boolean r14 = dl.J.v(r1)
            if (r14 == 0) goto L89
            r13.f24392c = r1
            r13.f24390a = r3
            r13.f24391b = r2
            java.lang.Object r14 = dl.J.l(r3, r13)
            if (r14 != r0) goto L66
        L65:
            return r0
        L66:
            com.braze.support.BrazeLogger r5 = com.braze.support.BrazeLogger.INSTANCE
            java.lang.String r6 = com.braze.dispatch.f.m
            com.braze.support.BrazeLogger$Priority r7 = com.braze.support.BrazeLogger.Priority.f25328V
            E5.c r10 = new E5.c
            r14 = 28
            r10.<init>(r14)
            r11 = 12
            r12 = 0
            r8 = 0
            r9 = 0
            com.braze.support.BrazeLogger.brazelog$default(r5, r6, r7, r8, r9, r10, r11, r12)
            com.braze.Braze$Companion r14 = com.braze.Braze.INSTANCE
            com.braze.dispatch.f r5 = r13.f24393d
            android.content.Context r5 = r5.f24395a
            com.braze.Braze r14 = r14.getInstance(r5)
            r14.requestImmediateDataFlush()
            goto L53
        L89:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.dispatch.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
