package com.braze;

import com.braze.enums.NotificationSubscriptionType;
import com.braze.storage.w2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class m0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NotificationSubscriptionType f24623b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(BrazeUser brazeUser, NotificationSubscriptionType notificationSubscriptionType, Continuation continuation) {
        super(2, continuation);
        this.f24622a = brazeUser;
        this.f24623b = notificationSubscriptionType;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f24622a, this.f24623b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new m0(this.f24622a, this.f24623b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        String key;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f24622a.userCache;
        NotificationSubscriptionType notificationSubscriptionType = this.f24623b;
        synchronized (w2Var) {
            if (notificationSubscriptionType != null) {
                try {
                    key = notificationSubscriptionType.getKey();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                key = null;
            }
            w2Var.c("push_subscribe", key);
        }
        return Unit.INSTANCE;
    }
}
