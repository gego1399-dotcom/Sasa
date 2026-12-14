package com.braze;

import com.braze.models.outgoing.AttributionData;
import com.braze.storage.w2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class z extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f25473a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AttributionData f25474b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(BrazeUser brazeUser, AttributionData attributionData, Continuation continuation) {
        super(2, continuation);
        this.f25473a = brazeUser;
        this.f25474b = attributionData;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f25473a, this.f25474b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new z(this.f25473a, this.f25474b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        JSONObject key;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f25473a.userCache;
        AttributionData attributionData = this.f25474b;
        synchronized (w2Var) {
            if (attributionData != null) {
                try {
                    key = attributionData.getKey();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                key = null;
            }
            w2Var.b(key);
        }
        return Unit.INSTANCE;
    }
}
