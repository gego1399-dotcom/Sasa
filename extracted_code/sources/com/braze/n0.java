package com.braze;

import com.braze.storage.w2;
import com.braze.support.ValidationUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class n0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24967a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24968b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.f24967a = brazeUser;
        this.f24968b = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f24967a, this.f24968b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new n0(this.f24967a, this.f24968b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        w2Var = this.f24967a.userCache;
        String key = this.f24968b;
        synchronized (w2Var) {
            Intrinsics.d(key, "key");
            w2Var.a(ValidationUtils.ensureBrazeFieldLength(key), JSONObject.NULL);
        }
        return Unit.INSTANCE;
    }
}
