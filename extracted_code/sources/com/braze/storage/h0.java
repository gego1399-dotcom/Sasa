package com.braze.storage;

import com.braze.support.BrazeLogger;
import f2.AbstractC3257g;
import gl.InterfaceC3447i;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class h0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25186a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f25187b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(DataStoreProvider dataStoreProvider, Continuation continuation) {
        super(2, continuation);
        this.f25187b = dataStoreProvider;
    }

    public static final String a() {
        return "Reading all data from DataStore.";
    }

    public static final String b() {
        return "Failed to read all data from DataStore";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f25187b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new h0(this.f25187b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25186a;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new defpackage.c(22), 12, (Object) null);
                InterfaceC3447i data = this.f25187b.getDataStore().getData();
                this.f25186a = 1;
                obj = gl.a0.l(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            return ((AbstractC3257g) obj).a();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new defpackage.c(23), 8, (Object) null);
            return kotlin.collections.t.f50853a;
        }
    }
}
