package com.braze.managers;

import A.B;
import M5.C0599c;
import com.braze.support.BrazeLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class c0 extends Cj.i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f24632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24633b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(g0 g0Var, long j10, Continuation continuation) {
        super(1, continuation);
        this.f24632a = g0Var;
        this.f24633b = j10;
    }

    public static final String a(long j10) {
        return B.l("TTL of ", j10, " expired, reconnecting");
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new c0(this.f24632a, this.f24633b, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new c0(this.f24632a, this.f24633b, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this.f24632a, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(this.f24633b, 0), 7, (Object) null);
        ((com.braze.communication.dust.i) this.f24632a.f24651c).b();
        this.f24632a.a(false);
        return Unit.INSTANCE;
    }
}
