package com.braze.storage;

import b2.InterfaceC1445h;
import com.braze.support.BrazeLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class y extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25318a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f25319b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(DataStoreProvider dataStoreProvider, Continuation continuation) {
        super(2, continuation);
        this.f25319b = dataStoreProvider;
    }

    public static final String a() {
        return "Clearing all data in file.";
    }

    public static final String b() {
        return "Failed to clear all data in file.";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f25319b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new y(this.f25319b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25318a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
                return obj;
            }
            ResultKt.a(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.n(10), 12, (Object) null);
            InterfaceC1445h dataStore = this.f25319b.getDataStore();
            x xVar = new x(null);
            this.f25318a = 1;
            Object o3 = A2.k.o(dataStore, xVar, this);
            return o3 == coroutine_suspended ? coroutine_suspended : o3;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.n(11), 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
