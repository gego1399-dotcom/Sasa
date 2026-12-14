package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.i4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2450i4 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32385j;

    /* renamed from: k, reason: collision with root package name */
    public int f32386k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ L6 f32387l;
    public final /* synthetic */ C2448i2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2450i4(L6 l62, C2448i2 c2448i2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32385j = i10;
        this.f32387l = l62;
        this.m = c2448i2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32385j) {
            case 0:
                return new C2450i4(this.f32387l, this.m, continuation, 0);
            default:
                return new C2450i4(this.f32387l, this.m, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f32385j) {
            case 0:
                return ((C2450i4) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C2450i4) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f32385j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f32386k;
                ResultKt.a(obj);
                if (i10 == 0) {
                    L6 l62 = this.f32387l;
                    C2602z4 c2602z4 = (C2602z4) l62.f31829a;
                    String str = (String) ((D3) l62.f31830b).f31585a;
                    this.f32386k = 1;
                    obj = c2602z4.c(str, this.m, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return (C2554u1) obj;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f32386k;
                ResultKt.a(obj);
                if (i11 != 0) {
                    return obj;
                }
                C2450i4 c2450i4 = new C2450i4(this.f32387l, this.m, null, 0);
                this.f32386k = 1;
                C2557u4 c2557u4 = new C2557u4(c2450i4);
                return c2557u4 != coroutine_suspended2 ? c2557u4 : coroutine_suspended2;
        }
    }
}
