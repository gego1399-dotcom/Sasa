package com.braze;

import com.braze.managers.j1;
import com.braze.models.FeatureFlag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class m extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Braze f24620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24621b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Braze braze, String str, Continuation continuation) {
        super(2, continuation);
        this.f24620a = braze;
        this.f24621b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f24620a, this.f24621b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new m(this.f24620a, this.f24621b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        if (((j1) this.f24620a.getUdm$android_sdk_base_release()).f24709o.G()) {
            return (FeatureFlag) CollectionsKt.L(((j1) this.f24620a.getUdm$android_sdk_base_release()).f24691B.c(this.f24621b));
        }
        return null;
    }
}
