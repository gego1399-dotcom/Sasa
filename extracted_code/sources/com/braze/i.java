package com.braze;

import com.braze.events.IValueCallback;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class i extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IValueCallback f24555a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f24556b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(IValueCallback iValueCallback, Braze braze, Continuation continuation) {
        super(2, continuation);
        this.f24555a = iValueCallback;
        this.f24556b = braze;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f24555a, this.f24556b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new i(this.f24555a, this.f24556b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        BrazeUser brazeUser;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        if (Braze.INSTANCE.isSdkDisabledOrDelayed()) {
            this.f24555a.onError();
            return Unit.INSTANCE;
        }
        IValueCallback iValueCallback = this.f24555a;
        brazeUser = this.f24556b.brazeUser;
        if (brazeUser != null) {
            iValueCallback.onSuccess(brazeUser);
            return Unit.INSTANCE;
        }
        Intrinsics.k("brazeUser");
        throw null;
    }
}
