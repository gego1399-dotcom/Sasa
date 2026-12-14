package com.braze;

import com.braze.managers.j1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class b extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Braze f24303a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Braze braze, Continuation continuation) {
        super(2, continuation);
        this.f24303a = braze;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f24303a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new b(this.f24303a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        if (((j1) this.f24303a.getUdm$android_sdk_base_release()).f24709o.D()) {
            return ((j1) this.f24303a.getUdm$android_sdk_base_release()).f24693D.a(true);
        }
        return null;
    }
}
