package com.braze;

import com.braze.managers.j1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class v extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Braze f25471a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f25472b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Braze braze, String str, Continuation continuation) {
        super(2, continuation);
        this.f25471a = braze;
        this.f25472b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f25471a, this.f25472b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new v(this.f25471a, this.f25472b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        return Boolean.valueOf(((j1) this.f25471a.getUdm$android_sdk_base_release()).f24716w.a(this.f25472b));
    }
}
