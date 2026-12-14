package com.braze.storage;

import A.B;
import com.braze.support.BrazeLogger;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class c0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f25147b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3255e f25148c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(DataStoreProvider dataStoreProvider, C3255e c3255e, Continuation continuation) {
        super(2, continuation);
        this.f25147b = dataStoreProvider;
        this.f25148c = c3255e;
    }

    public static final String a(C3255e c3255e) {
        return B.m("Checking if data store contains data for key: ", c3255e.f44413a, ".");
    }

    public static final String b(C3255e c3255e) {
        return B.m("Failed to read data for key: ", c3255e.f44413a, ". Using default value: false.");
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f25147b, this.f25148c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new c0(this.f25147b, this.f25148c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25146a;
        boolean z5 = false;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.j(this.f25148c, 0), 12, (Object) null);
                b0 b0Var = new b0(this.f25147b.getDataStore().getData(), this.f25148c);
                this.f25146a = 1;
                obj = gl.a0.n(b0Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            if (obj != null) {
                z5 = true;
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.j(this.f25148c, 1), 8, (Object) null);
        }
        return Boolean.valueOf(z5);
    }
}
