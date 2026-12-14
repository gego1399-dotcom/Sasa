package com.google.android.recaptcha.internal;

import B.C0133e0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class X3 extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public int f32128j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f32129k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2378a4 f32130l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X3(long j10, C2378a4 c2378a4, Continuation continuation) {
        super(1, continuation);
        this.f32129k = j10;
        this.f32130l = c2378a4;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new X3(this.f32129k, this.f32130l, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((X3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f32128j;
        ResultKt.a(obj);
        if (i10 == 0) {
            C0133e0 c0133e0 = new C0133e0(this.f32130l, null, 16);
            this.f32128j = 1;
            if (dl.N0.b(this.f32129k, c0133e0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
