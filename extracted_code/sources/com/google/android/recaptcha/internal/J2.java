package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class J2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f31784j;

    /* renamed from: k, reason: collision with root package name */
    public int f31785k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C5066c f31786l;
    public final /* synthetic */ Q1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J2(C5066c c5066c, Q1 q12, Continuation continuation, int i10) {
        super(2, continuation);
        this.f31784j = i10;
        this.f31786l = c5066c;
        this.m = q12;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f31784j) {
            case 0:
                return new J2(this.f31786l, this.m, continuation, 0);
            default:
                return new J2(this.f31786l, this.m, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f31784j) {
            case 0:
                return ((J2) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((J2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f31784j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f31785k;
                C5066c c5066c = this.f31786l;
                try {
                    if (i10 != 0) {
                        ResultKt.a(obj);
                    } else {
                        ResultKt.a(obj);
                        Ve.a aVar = (Ve.a) c5066c.f56856b;
                        Q1 q12 = this.m;
                        this.f31785k = 1;
                        obj = aVar.t(q12, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return (R1) obj;
                } catch (Exception e10) {
                    throw C5066c.H(c5066c, e10);
                }
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f31785k;
                ResultKt.a(obj);
                if (i11 != 0) {
                    return obj;
                }
                J2 j22 = new J2(this.f31786l, this.m, null, 0);
                this.f31785k = 1;
                C2548t4 c2548t4 = new C2548t4(64, j22, null);
                return c2548t4 != coroutine_suspended2 ? c2548t4 : coroutine_suspended2;
        }
    }
}
