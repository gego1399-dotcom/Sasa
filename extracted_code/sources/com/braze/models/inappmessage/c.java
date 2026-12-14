package com.braze.models.inappmessage;

import com.braze.managers.m0;
import com.braze.managers.r;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class c extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f24840a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InAppMessageBase f24841b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f24842c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, InAppMessageBase inAppMessageBase, m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f24840a = str;
        this.f24841b = inAppMessageBase;
        this.f24842c = m0Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f24840a, this.f24841b, this.f24842c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        com.braze.models.k m = com.braze.models.outgoing.event.b.f24849g.m(this.f24840a, this.f24841b.getMessageExtras());
        if (m != null) {
            ((r) this.f24842c).a(m);
        }
        return Unit.INSTANCE;
    }
}
