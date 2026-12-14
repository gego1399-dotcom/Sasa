package com.braze.triggers.managers;

import Cj.i;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class e extends i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f25432a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f25433b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.events.b f25434c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f25435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.braze.triggers.actions.a aVar, f fVar, com.braze.triggers.events.b bVar, long j10, Continuation continuation) {
        super(1, continuation);
        this.f25432a = aVar;
        this.f25433b = fVar;
        this.f25434c = bVar;
        this.f25435d = j10;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new e(this.f25432a, this.f25433b, this.f25434c, this.f25435d, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((e) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        com.braze.triggers.actions.a aVar = this.f25432a;
        f fVar = this.f25433b;
        aVar.a(fVar.f25438a, fVar.f25440c, this.f25434c, this.f25435d);
        return Unit.INSTANCE;
    }
}
