package com.braze.triggers.managers;

import A.B;
import Cj.i;
import M5.C0599c;
import com.braze.support.BrazeLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class d extends i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f25427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f25428b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.events.b f25429c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f25430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f25431e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, com.braze.triggers.actions.a aVar, com.braze.triggers.events.b bVar, long j10, long j11, Continuation continuation) {
        super(1, continuation);
        this.f25427a = fVar;
        this.f25428b = aVar;
        this.f25429c = bVar;
        this.f25430d = j10;
        this.f25431e = j11;
    }

    public static final String a(long j10) {
        return B.l("Performing triggered action after a delay of ", j10, " ms.");
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new d(this.f25427a, this.f25428b, this.f25429c, this.f25430d, this.f25431e, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((d) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this.f25427a, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(this.f25431e, 10), 7, (Object) null);
        com.braze.triggers.actions.a aVar = this.f25428b;
        f fVar = this.f25427a;
        aVar.a(fVar.f25438a, fVar.f25440c, this.f25429c, this.f25430d);
        return Unit.INSTANCE;
    }
}
