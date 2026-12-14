package com.google.android.recaptcha.internal;

import dl.C3067t;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class Y3 extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public int f32140j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2584x4 f32141k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2378a4 f32142l;
    public final /* synthetic */ long m;
    public final /* synthetic */ C3067t n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y3(long j10, C2378a4 c2378a4, C2584x4 c2584x4, C3067t c3067t, Continuation continuation) {
        super(1, continuation);
        this.f32141k = c2584x4;
        this.f32142l = c2378a4;
        this.m = j10;
        this.n = c3067t;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new Y3(this.m, this.f32142l, this.f32141k, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((Y3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f32140j;
        ResultKt.a(obj);
        if (i10 != 0) {
            return obj;
        }
        A2 a2 = new A2(this.f32142l, this.m, this.n, (Continuation) null);
        this.f32140j = 1;
        C2584x4 c2584x4 = this.f32141k;
        c2584x4.getClass();
        Object a10 = new C2548t4(41, a2, null).a(c2584x4, this);
        return a10 == coroutine_suspended ? coroutine_suspended : a10;
    }
}
