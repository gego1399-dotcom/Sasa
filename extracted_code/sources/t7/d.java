package t7;

import O7.g;
import com.checkout.components.interfaces.component.PaymentStateWriter;
import gl.InterfaceC3447i;
import gl.a0;
import gl.l0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m7.p;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final g f55136a;

    /* renamed from: b, reason: collision with root package name */
    public final B7.a f55137b;

    /* renamed from: c, reason: collision with root package name */
    public final K8.a f55138c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f55139d;

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f55140e;

    /* renamed from: f, reason: collision with root package name */
    public final PaymentStateWriter f55141f;

    public d(g paymentStateManager, B7.a tokenRepository, K8.a logDetails, Function1 function1, Function1 function12, PaymentStateWriter paymentStateWriter) {
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(tokenRepository, "tokenRepository");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(paymentStateWriter, "paymentStateWriter");
        this.f55136a = paymentStateManager;
        this.f55137b = tokenRepository;
        this.f55138c = logDetails;
        this.f55139d = function1;
        this.f55140e = function12;
        this.f55141f = paymentStateWriter;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.checkout.components.interfaces.component.PaymentButtonAction r18, java.lang.Boolean r19, kotlin.jvm.functions.Function0 r20, boolean r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t7.d.a(com.checkout.components.interfaces.component.PaymentButtonAction, java.lang.Boolean, kotlin.jvm.functions.Function0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object b(p pVar) {
        Object value;
        g gVar = this.f55136a;
        l0 l0Var = gVar.f11206w;
        do {
            value = l0Var.getValue();
            ((Boolean) value).getClass();
        } while (!l0Var.h(value, Boolean.TRUE));
        return a0.l((InterfaceC3447i) gVar.f11186B.getValue(), pVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if (a(r2, null, new t6.e(12), true, r6) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r8 == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof m7.l
            if (r0 == 0) goto L14
            r0 = r8
            m7.l r0 = (m7.l) r0
            int r1 = r0.f51675l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51675l = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            m7.l r0 = new m7.l
            r0.<init>(r7, r8)
            goto L12
        L1a:
            java.lang.Object r8 = r6.f51673j
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f51675l
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.a(r8)
            goto L6b
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L36:
            kotlin.ResultKt.a(r8)
            goto L4a
        L3a:
            kotlin.ResultKt.a(r8)
            kotlin.jvm.functions.Function1 r8 = r7.f55140e
            if (r8 == 0) goto L55
            r6.f51675l = r3
            java.lang.Object r8 = r8.invoke(r6)
            if (r8 != r0) goto L4a
            goto L6a
        L4a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L55
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L55:
            r8 = r2
            com.checkout.components.interfaces.component.PaymentButtonAction r2 = com.checkout.components.interfaces.component.PaymentButtonAction.PAYMENT
            r6.f51675l = r8
            t6.e r4 = new t6.e
            r8 = 12
            r4.<init>(r8)
            r3 = 0
            r5 = 1
            r1 = r7
            java.lang.Object r8 = r1.a(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L6b
        L6a:
            return r0
        L6b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t7.d.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if (a(r2, null, new t6.e(12), true, r6) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r8 == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(Cj.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof m7.m
            if (r0 == 0) goto L14
            r0 = r8
            m7.m r0 = (m7.m) r0
            int r1 = r0.f51678l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51678l = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            m7.m r0 = new m7.m
            r0.<init>(r7, r8)
            goto L12
        L1a:
            java.lang.Object r8 = r6.f51676j
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f51678l
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.a(r8)
            goto L6b
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L36:
            kotlin.ResultKt.a(r8)
            goto L4a
        L3a:
            kotlin.ResultKt.a(r8)
            kotlin.jvm.functions.Function1 r8 = r7.f55140e
            if (r8 == 0) goto L55
            r6.f51678l = r3
            java.lang.Object r8 = r8.invoke(r6)
            if (r8 != r0) goto L4a
            goto L6a
        L4a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L55
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L55:
            r8 = r2
            com.checkout.components.interfaces.component.PaymentButtonAction r2 = com.checkout.components.interfaces.component.PaymentButtonAction.TOKENIZE
            r6.f51678l = r8
            t6.e r4 = new t6.e
            r8 = 12
            r4.<init>(r8)
            r3 = 0
            r5 = 1
            r1 = r7
            java.lang.Object r8 = r1.a(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L6b
        L6a:
            return r0
        L6b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t7.d.d(Cj.c):java.lang.Object");
    }
}
