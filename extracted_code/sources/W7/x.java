package W7;

import D.C0229b;
import com.checkout.components.interfaces.model.paymentsession.AuthenticationHints;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.rememberme.model.CustomerInfo;
import dl.G;
import dl.J;
import gl.C3434V;
import gl.a0;
import gl.l0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final CheckoutRememberMe f17731a;

    /* renamed from: b, reason: collision with root package name */
    public final AuthenticationHints f17732b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17733c;

    /* renamed from: d, reason: collision with root package name */
    public final CustomerInfo f17734d;

    /* renamed from: e, reason: collision with root package name */
    public final G f17735e;

    /* renamed from: f, reason: collision with root package name */
    public final U.f f17736f;

    /* renamed from: g, reason: collision with root package name */
    public final C0229b f17737g;

    /* renamed from: h, reason: collision with root package name */
    public final d f17738h;

    /* renamed from: i, reason: collision with root package name */
    public final d f17739i;

    /* renamed from: j, reason: collision with root package name */
    public final d f17740j;

    /* renamed from: k, reason: collision with root package name */
    public final l0 f17741k;

    /* renamed from: l, reason: collision with root package name */
    public final C3434V f17742l;
    public final l0 m;
    public final C3434V n;

    /* renamed from: o, reason: collision with root package name */
    public final l0 f17743o;

    /* renamed from: p, reason: collision with root package name */
    public final C3434V f17744p;

    /* renamed from: q, reason: collision with root package name */
    public final l0 f17745q;

    /* renamed from: r, reason: collision with root package name */
    public final C3434V f17746r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17747s;

    /* renamed from: t, reason: collision with root package name */
    public StoredCardInstrument f17748t;

    public x(CheckoutRememberMe checkoutRememberMe, AuthenticationHints authenticationHints, String str, CustomerInfo customerInfo, il.d scope, U.f fVar, C0229b c0229b, d dVar, d dVar2, d dVar3) {
        Intrinsics.d(scope, "scope");
        this.f17731a = checkoutRememberMe;
        this.f17732b = authenticationHints;
        this.f17733c = str;
        this.f17734d = customerInfo;
        this.f17735e = scope;
        this.f17736f = fVar;
        this.f17737g = c0229b;
        this.f17738h = dVar;
        this.f17739i = dVar2;
        this.f17740j = dVar3;
        l0 c2 = a0.c(l.f17693a);
        this.f17741k = c2;
        this.f17742l = new C3434V(c2);
        Boolean bool = Boolean.FALSE;
        l0 c4 = a0.c(bool);
        this.m = c4;
        this.n = new C3434V(c4);
        l0 c10 = a0.c(v.f17727a);
        this.f17743o = c10;
        this.f17744p = new C3434V(c10);
        l0 c11 = a0.c(bool);
        this.f17745q = c11;
        this.f17746r = new C3434V(c11);
        J.x(scope, null, null, new C0229b(this, (Continuation) null, 17), 3);
    }

    public final void a() {
        this.f17747s = false;
        this.f17748t = null;
        v vVar = v.f17727a;
        l0 l0Var = this.f17743o;
        l0Var.getClass();
        l0Var.j(null, vVar);
        Boolean bool = Boolean.FALSE;
        l0 l0Var2 = this.m;
        l0Var2.getClass();
        l0Var2.j(null, bool);
        Boolean bool2 = Boolean.TRUE;
        l0 l0Var3 = this.f17745q;
        l0Var3.getClass();
        l0Var3.j(null, bool2);
        this.f17739i.invoke();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (r2 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.jvm.functions.Function1 r9, Cj.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof V7.C
            if (r0 == 0) goto L13
            r0 = r10
            V7.C r0 = (V7.C) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            V7.C r0 = new V7.C
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f16779l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.jvm.functions.Function1 r9 = r0.f16777j
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            kotlin.ResultKt.a(r10)
            return r10
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument r9 = r0.f16778k
            kotlin.jvm.functions.Function1 r2 = r0.f16777j
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.ResultKt.a(r10)
            r7 = r10
            r10 = r9
            r9 = r2
            r2 = r7
            goto L6a
        L47:
            kotlin.ResultKt.a(r10)
            W7.d r10 = r8.f17740j
            java.lang.Object r10 = r10.invoke()
            com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument r10 = (com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument) r10
            Ki.h r2 = new Ki.h
            r6 = 1
            r2.<init>(r3, r5, r6)
            r6 = r9
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r0.f16777j = r6
            r0.f16778k = r10
            r0.n = r4
            gl.V r6 = r8.f17742l
            java.lang.Object r2 = gl.a0.m(r6, r2, r0)
            if (r2 != r1) goto L6a
            goto L7c
        L6a:
            W7.l r2 = (W7.l) r2
            W7.l r6 = W7.l.f17695c
            if (r2 != r6) goto L7e
            r0.f16777j = r5
            r0.f16778k = r5
            r0.n = r3
            java.lang.Object r9 = r9.invoke(r0)
            if (r9 != r1) goto L7d
        L7c:
            return r1
        L7d:
            return r9
        L7e:
            com.checkout.components.rememberme.CheckoutRememberMe r9 = r8.f17731a
            gl.j0 r0 = r9.clientTokenFlow()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L9c
            m9.j r10 = new m9.j
            gl.j0 r9 = r9.clientTokenFlow()
            java.lang.Object r9 = r9.getValue()
            java.lang.String r9 = (java.lang.String) r9
            r10.<init>(r4, r9)
            return r10
        L9c:
            r8.f17747s = r4
            r8.f17748t = r10
            W7.v r9 = W7.v.f17727a
            gl.l0 r10 = r8.f17743o
            r10.getClass()
            r10.j(r5, r9)
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            gl.l0 r10 = r8.m
            r10.getClass()
            r10.j(r5, r9)
            m9.j r9 = new m9.j
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: W7.x.b(kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }
}
