package com.braze;

import com.braze.managers.j1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class n extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Braze f24965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24966b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Braze braze, String str, Continuation continuation) {
        super(2, continuation);
        this.f24965a = braze;
        this.f24966b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f24965a, this.f24966b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new n(this.f24965a, this.f24966b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        return Boolean.valueOf(((j1) this.f24965a.getUdm$android_sdk_base_release()).f24692C.f(this.f24966b));
    }
}
