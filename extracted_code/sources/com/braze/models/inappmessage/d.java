package com.braze.models.inappmessage;

import com.braze.events.internal.f0;
import com.braze.managers.m0;
import com.braze.managers.r;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class d extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InAppMessageBase f24843a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InAppMessageBase inAppMessageBase, Continuation continuation) {
        super(2, continuation);
        this.f24843a = inAppMessageBase;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f24843a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new d(this.f24843a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        m0 brazeManager;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        atomicBoolean = this.f24843a.clickLogged;
        if (atomicBoolean.get() && (brazeManager = this.f24843a.getBrazeManager()) != null) {
            ((com.braze.events.d) ((r) brazeManager).f24750d).b(new f0(new com.braze.triggers.events.d(this.f24843a.getTriggerId())), f0.class);
        }
        return Unit.INSTANCE;
    }
}
