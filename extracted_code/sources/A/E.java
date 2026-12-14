package A;

import gl.InterfaceC3448j;
import h0.C0;
import h0.InterfaceC3475b0;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class E implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f14b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f16d;

    public E(InterfaceC3475b0 interfaceC3475b0, InterfaceC3475b0 interfaceC3475b02, C0 c0) {
        this.f13a = 1;
        this.f14b = interfaceC3475b0;
        this.f15c = interfaceC3475b02;
        this.f16d = c0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            int r0 = r4.f13a
            switch(r0) {
                case 0: goto L9f;
                case 1: goto L77;
                case 2: goto L1d;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f15c
            Aj.k r0 = (Aj.k) r0
            java.lang.Object r1 = r4.f14b
            com.shakebugs.shake.internal.V r1 = (com.shakebugs.shake.internal.V) r1
            java.lang.Object r2 = r4.f16d
            java.lang.Object r5 = Ol.d.O(r0, r5, r2, r1, r6)
            java.lang.Object r6 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L1a
            goto L1c
        L1a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L1c:
            return r5
        L1d:
            boolean r0 = r6 instanceof gi.C3398n
            if (r0 == 0) goto L30
            r0 = r6
            gi.n r0 = (gi.C3398n) r0
            int r1 = r0.f45419k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L30
            int r1 = r1 - r2
            r0.f45419k = r1
            goto L35
        L30:
            gi.n r0 = new gi.n
            r0.<init>(r4, r6)
        L35:
            java.lang.Object r6 = r0.f45418j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f45419k
            r3 = 1
            if (r2 == 0) goto L4e
            if (r2 != r3) goto L46
            kotlin.ResultKt.a(r6)
            goto L74
        L46:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L4e:
            kotlin.ResultKt.a(r6)
            java.lang.Object r6 = r4.f15c
            gl.j r6 = (gl.InterfaceC3448j) r6
            f2.g r5 = (f2.AbstractC3257g) r5
            java.lang.Object r2 = r4.f16d
            f2.e r2 = (f2.C3255e) r2
            java.lang.Object r5 = r5.b(r2)
            java.lang.Object r2 = r4.f14b
            gi.C r2 = (gi.C3380C) r2
            W4.f r2 = r2.f45375c
            java.lang.Object r5 = gi.AbstractC3381D.c(r5, r2)
            java.lang.Double r5 = (java.lang.Double) r5
            r0.f45419k = r3
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L74
            goto L76
        L74:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L76:
            return r1
        L77:
            e.a r5 = (e.C3080a) r5
            java.lang.Object r6 = r4.f14b
            h0.b0 r6 = (h0.InterfaceC3475b0) r6
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            r0 = 1
            if (r6 <= r0) goto L9c
            java.lang.Object r6 = r4.f15c
            h0.b0 r6 = (h0.InterfaceC3475b0) r6
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.setValue(r0)
            java.lang.Object r6 = r4.f16d
            h0.C0 r6 = (h0.C0) r6
            float r5 = r5.f43061c
            r6.g(r5)
        L9c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L9f:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.Object r6 = r4.f16d
            B.I0 r6 = (B.I0) r6
            java.lang.Object r0 = r4.f15c
            h0.l0 r0 = (h0.C3495l0) r0
            if (r5 == 0) goto Ld2
            java.lang.Object r5 = r4.f14b
            h0.b0 r5 = (h0.InterfaceC3475b0) r5
            java.lang.Object r5 = r5.getValue()
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            B.O0 r1 = r6.f1015a
            java.lang.Object r1 = r1.C2()
            h0.b0 r6 = r6.f1018d
            h0.H0 r6 = (h0.H0) r6
            java.lang.Object r6 = r6.getValue()
            java.lang.Object r5 = r5.invoke(r1, r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto Ld3
        Ld2:
            r5 = 0
        Ld3:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r0.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: A.E.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ E(Object obj, Object obj2, Object obj3, int i10) {
        this.f13a = i10;
        this.f15c = obj;
        this.f16d = obj2;
        this.f14b = obj3;
    }

    public E(InterfaceC3448j interfaceC3448j, Aj.k kVar) {
        this.f13a = 3;
        this.f15c = kVar;
        this.f16d = il.h.k(kVar);
        this.f14b = new com.shakebugs.shake.internal.V(interfaceC3448j, (Continuation) null, 13);
    }
}
