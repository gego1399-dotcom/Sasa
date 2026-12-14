package com.google.android.recaptcha.internal;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class L3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f31823j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f31824k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f31825l;
    public final /* synthetic */ long m;
    public final /* synthetic */ B9.q n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C2554u1 f31826o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L3(long j10, B9.q qVar, C2554u1 c2554u1, Continuation continuation) {
        super(2, continuation);
        this.m = j10;
        this.n = qVar;
        this.f31826o = c2554u1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f31823j) {
            case 0:
                L3 l32 = new L3(this.n, this.f31826o, this.m, continuation);
                l32.f31825l = obj;
                return l32;
            default:
                L3 l33 = new L3(this.m, this.n, this.f31826o, continuation);
                l33.f31825l = obj;
                return l33;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C2584x4 c2584x4 = (C2584x4) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f31823j) {
        }
        return ((L3) create(c2584x4, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2584x4 c2584x4;
        I2 q5;
        Object c2;
        switch (this.f31823j) {
            case 0:
                B9.q qVar = this.n;
                E3 e32 = (E3) qVar.f1758g;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f31824k;
                try {
                    if (i10 == 0) {
                        ResultKt.a(obj);
                        c2584x4 = (C2584x4) this.f31825l;
                        B9.g gVar = (B9.g) qVar.f1752a;
                        C2554u1 c2554u1 = this.f31826o;
                        if (c2554u1.G()) {
                            C2446i0 q10 = gVar.q(false);
                            D2 d22 = new D2(kotlin.collections.o.h(gVar.r(true)));
                            com.google.android.gms.auth.api.signin.internal.i iVar = (com.google.android.gms.auth.api.signin.internal.i) gVar.f1731e;
                            q5 = new L6(q10, d22, (J4) iVar.f28678c, (C5066c) gVar.f1732f, (E3) gVar.f1736j);
                        } else {
                            q5 = gVar.q(true);
                        }
                        qVar.f1757f = q5;
                        long j10 = this.m;
                        this.f31825l = c2584x4;
                        this.f31824k = 1;
                        c2 = q5.c(j10, c2554u1);
                        if (c2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            if (i10 == 2) {
                                ResultKt.a(obj);
                                return Unit.INSTANCE;
                            }
                            C2592y3 c2592y3 = (C2592y3) this.f31825l;
                            ResultKt.a(obj);
                            throw c2592y3;
                        }
                        C2584x4 c2584x42 = (C2584x4) this.f31825l;
                        ResultKt.a(obj);
                        c2584x4 = c2584x42;
                        c2 = obj;
                    }
                    this.f31825l = null;
                    this.f31824k = 2;
                    if (((C2548t4) c2).a(c2584x4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                } catch (C2592y3 e10) {
                    dl.J.j(e32.f31631a.f47216a);
                    List p22 = al.m.p2(dl.J.q(e32.f31631a.f47216a).d());
                    this.f31825l = e10;
                    this.f31824k = 3;
                    if (kc.d.C(p22, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw e10;
                }
            default:
                C2583x3 c2583x3 = C2583x3.f32727B0;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                try {
                    if (this.f31824k != 0) {
                        ResultKt.a(obj);
                        c2583x3 = c2583x3;
                    } else {
                        ResultKt.a(obj);
                        C2584x4 c2584x43 = (C2584x4) this.f31825l;
                        long j11 = this.m;
                        A2 a2 = new A2(c2584x43, this.n, this.f31826o, j11, (Continuation) null, 5);
                        this.f31824k = 1;
                        Object b7 = dl.N0.b(j11, a2, this);
                        c2583x3 = b7;
                        if (b7 == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    }
                    return Unit.INSTANCE;
                } catch (C2592y3 e11) {
                    throw e11;
                } catch (dl.K0 e12) {
                    throw new C2592y3(c2583x3, C2583x3.f32762c, e12.getMessage(), 8);
                } catch (Exception e13) {
                    throw new C2592y3(c2583x3, C2583x3.f32724A, e13.getMessage(), 8);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L3(B9.q qVar, C2554u1 c2554u1, long j10, Continuation continuation) {
        super(2, continuation);
        this.n = qVar;
        this.f31826o = c2554u1;
        this.m = j10;
    }
}
