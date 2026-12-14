package com.google.android.recaptcha.internal;

import B.C0136g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class T4 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32031j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f32032k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f32033l;
    public final /* synthetic */ C2554u1 m;
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T4(com.google.android.gms.auth.api.signin.internal.i iVar, C2554u1 c2554u1, Continuation continuation) {
        super(2, continuation);
        this.n = iVar;
        this.m = c2554u1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32031j) {
            case 0:
                T4 t42 = new T4(this.n, this.m, continuation);
                t42.f32033l = obj;
                return t42;
            default:
                T4 t43 = new T4(this.m, this.n, continuation);
                t43.f32033l = obj;
                return t43;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C2584x4 c2584x4 = (C2584x4) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f32031j) {
        }
        return ((T4) create(c2584x4, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2584x4 c2584x4;
        C2584x4 c2584x42;
        switch (this.f32031j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f32032k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    c2584x4 = (C2584x4) this.f32033l;
                    C0136g c0136g = new C0136g(this.n, this.m, c2584x4, (Continuation) null);
                    this.f32033l = c2584x4;
                    this.f32032k = 1;
                    C2548t4 c2548t4 = new C2548t4(74, c0136g, null);
                    if (c2548t4 != coroutine_suspended) {
                        obj = c2548t4;
                    }
                } else if (i10 != 1) {
                    ResultKt.a(obj);
                    break;
                } else {
                    c2584x4 = (C2584x4) this.f32033l;
                    ResultKt.a(obj);
                }
                this.f32033l = null;
                this.f32032k = 2;
                if (((C2548t4) obj).a(c2584x4, this) == coroutine_suspended) {
                }
                break;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f32032k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    c2584x42 = (C2584x4) this.f32033l;
                    C2492n1 B10 = C2501o1.B();
                    C2554u1 c2554u1 = this.m;
                    String x10 = c2554u1.z().x();
                    B10.b();
                    ((C2501o1) B10.f31925b).D(x10);
                    E w6 = c2554u1.B().w();
                    B10.b();
                    ((C2501o1) B10.f31925b).H(w6);
                    E z5 = c2554u1.z().z();
                    B10.b();
                    ((C2501o1) B10.f31925b).E(z5);
                    String A9 = c2554u1.z().A();
                    B10.b();
                    ((C2501o1) B10.f31925b).F(A9);
                    String B11 = c2554u1.z().B();
                    B10.b();
                    ((C2501o1) B10.f31925b).G(B11);
                    C2501o1 c2501o1 = (C2501o1) B10.e();
                    J4 j42 = (J4) this.n.f28678c;
                    this.f32033l = c2584x42;
                    this.f32032k = 1;
                    obj = new C2548t4(j42.f31951g, new C0136g(j42, c2501o1, (Continuation) null, 10), null);
                    if (obj == coroutine_suspended2) {
                    }
                } else if (i11 != 1) {
                    ResultKt.a(obj);
                    break;
                } else {
                    c2584x42 = (C2584x4) this.f32033l;
                    ResultKt.a(obj);
                }
                this.f32033l = null;
                this.f32032k = 2;
                if (((C2548t4) obj).a(c2584x42, this) == coroutine_suspended2) {
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T4(C2554u1 c2554u1, com.google.android.gms.auth.api.signin.internal.i iVar, Continuation continuation) {
        super(2, continuation);
        this.m = c2554u1;
        this.n = iVar;
    }
}
