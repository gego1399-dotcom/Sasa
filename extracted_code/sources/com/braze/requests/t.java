package com.braze.requests;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class t extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f25086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.h f25087b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.c f25088c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, com.braze.requests.framework.h hVar, com.braze.requests.framework.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f25086a = uVar;
        this.f25087b = hVar;
        this.f25088c = cVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f25086a, this.f25087b, this.f25088c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        u uVar = this.f25086a;
        new d(this.f25087b, uVar.f25089a, uVar.f25090b, uVar.f25091c, uVar.f25094f, uVar.f25092d, uVar.f25093e, uVar.f25095g, this.f25088c).c();
        return Unit.INSTANCE;
    }
}
