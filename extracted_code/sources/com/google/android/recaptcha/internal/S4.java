package com.google.android.recaptcha.internal;

import B.C0127b0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class S4 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f31997j;

    /* renamed from: k, reason: collision with root package name */
    public int f31998k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f31999l;
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S4(com.google.android.gms.auth.api.signin.internal.i iVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f31997j = i10;
        this.m = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f31997j) {
            case 0:
                S4 s42 = new S4(this.m, continuation, 0);
                s42.f31999l = obj;
                return s42;
            default:
                S4 s43 = new S4(this.m, continuation, 1);
                s43.f31999l = obj;
                return s43;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C2584x4 c2584x4 = (C2584x4) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f31997j) {
        }
        return ((S4) create(c2584x4, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2584x4 c2584x4;
        C2584x4 c2584x42;
        switch (this.f31997j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f31998k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    c2584x4 = (C2584x4) this.f31999l;
                    J4 j42 = (J4) this.m.f28678c;
                    this.f31999l = c2584x4;
                    this.f31998k = 1;
                    obj = R4.a(j42);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        ResultKt.a(obj);
                        return (C2501o1) obj;
                    }
                    c2584x4 = (C2584x4) this.f31999l;
                    ResultKt.a(obj);
                }
                this.f31999l = null;
                this.f31998k = 2;
                obj = ((C2557u4) obj).f32679a.invoke(c2584x4, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (C2501o1) obj;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f31998k;
                Continuation continuation = null;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    c2584x42 = (C2584x4) this.f31999l;
                    C0127b0 c0127b0 = new C0127b0(this.m, c2584x42, continuation, 18);
                    this.f31999l = c2584x42;
                    this.f31998k = 1;
                    C2548t4 c2548t4 = new C2548t4(75, c0127b0, null);
                    if (c2548t4 != coroutine_suspended2) {
                        obj = c2548t4;
                    }
                    return coroutine_suspended2;
                }
                if (i11 != 1) {
                    ResultKt.a(obj);
                    return obj;
                }
                c2584x42 = (C2584x4) this.f31999l;
                ResultKt.a(obj);
                this.f31999l = null;
                this.f31998k = 2;
                Object a2 = ((C2548t4) obj).a(c2584x42, this);
                if (a2 != coroutine_suspended2) {
                    return a2;
                }
                return coroutine_suspended2;
        }
    }
}
