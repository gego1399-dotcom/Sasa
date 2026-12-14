package com.braze;

import com.braze.managers.j1;
import com.braze.support.r;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class e extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f24411a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f24412b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, Braze braze, Continuation continuation) {
        super(2, continuation);
        this.f24411a = str;
        this.f24412b = braze;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f24411a, this.f24412b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new e(this.f24411a, this.f24412b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        String str = this.f24411a;
        if (str == null) {
            return null;
        }
        return r.a(str, ((j1) this.f24412b.getUdm$android_sdk_base_release()).f24718y);
    }
}
