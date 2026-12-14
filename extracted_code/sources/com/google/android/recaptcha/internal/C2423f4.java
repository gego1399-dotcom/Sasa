package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.f4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2423f4 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32313j;

    /* renamed from: k, reason: collision with root package name */
    public int f32314k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ D3 f32315l;
    public final /* synthetic */ M1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2423f4(D3 d32, M1 m12, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32313j = i10;
        this.f32315l = d32;
        this.m = m12;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32313j) {
            case 0:
                return new C2423f4(this.f32315l, this.m, continuation, 0);
            default:
                return new C2423f4(this.f32315l, this.m, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f32313j) {
            case 0:
                return ((C2423f4) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C2423f4) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f32313j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f32314k;
                D3 d32 = this.f32315l;
                try {
                    if (i10 != 0) {
                        ResultKt.a(obj);
                    } else {
                        ResultKt.a(obj);
                        C2602z4 c2602z4 = (C2602z4) d32.f31586b;
                        D3 d33 = (D3) d32.f31585a;
                        M1 m12 = this.m;
                        this.f32314k = 1;
                        obj = c2602z4.b(d33, m12, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return (N1) obj;
                } catch (Exception e10) {
                    throw D3.c(d32, e10);
                }
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f32314k;
                ResultKt.a(obj);
                if (i11 != 0) {
                    return obj;
                }
                C2423f4 c2423f4 = new C2423f4(this.f32315l, this.m, null, 0);
                this.f32314k = 1;
                C2548t4 c2548t4 = new C2548t4(48, c2423f4, null);
                return c2548t4 != coroutine_suspended2 ? c2548t4 : coroutine_suspended2;
        }
    }
}
