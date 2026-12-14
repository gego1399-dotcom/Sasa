package com.braze;

import com.braze.storage.w2;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24304a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24305b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24306c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(BrazeUser brazeUser, String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f24304a = brazeUser;
        this.f24305b = str;
        this.f24306c = obj;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f24304a, this.f24305b, this.f24306c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f24304a.userCache;
        String key = this.f24305b;
        Object value = this.f24306c;
        synchronized (w2Var) {
            Intrinsics.d(key, "key");
            Intrinsics.d(value, "value");
            w2Var.a(key, value);
        }
        return Unit.INSTANCE;
    }
}
