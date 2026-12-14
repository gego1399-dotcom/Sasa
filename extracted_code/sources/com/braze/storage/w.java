package com.braze.storage;

import b2.InterfaceC1445h;
import com.braze.storage.w;
import com.braze.support.BrazeLogger;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class w extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25294a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f25295b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3255e f25296c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(DataStoreProvider dataStoreProvider, C3255e c3255e, Continuation continuation) {
        super(2, continuation);
        this.f25295b = dataStoreProvider;
        this.f25296c = c3255e;
    }

    public static final String a(C3255e c3255e) {
        return "Clearing all data for key: " + c3255e + ".";
    }

    public static final String b(C3255e c3255e) {
        return "Failed to clear data for key: " + c3255e + ".";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f25295b, this.f25296c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new w(this.f25295b, this.f25296c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25294a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
                return obj;
            }
            ResultKt.a(obj);
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            String tag = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
            final C3255e c3255e = this.f25296c;
            final int i11 = 0;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Function0() { // from class: b6.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            return w.a(c3255e);
                        default:
                            return w.b(c3255e);
                    }
                }
            }, 12, (Object) null);
            InterfaceC1445h dataStore = this.f25295b.getDataStore();
            v vVar = new v(this.f25296c, null);
            this.f25294a = 1;
            Object o3 = A2.k.o(dataStore, vVar, this);
            return o3 == coroutine_suspended ? coroutine_suspended : o3;
        } catch (Exception e10) {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            String tag2 = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority2 = BrazeLogger.Priority.f25326E;
            final C3255e c3255e2 = this.f25296c;
            final int i12 = 1;
            BrazeLogger.brazelog$default(brazeLogger2, tag2, priority2, (Throwable) e10, false, new Function0() { // from class: b6.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i12) {
                        case 0:
                            return w.a(c3255e2);
                        default:
                            return w.b(c3255e2);
                    }
                }
            }, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
