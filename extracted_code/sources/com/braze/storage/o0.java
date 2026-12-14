package com.braze.storage;

import b2.InterfaceC1445h;
import com.braze.support.BrazeLogger;
import dl.G;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class o0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25231a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f25232b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25233c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3255e f25234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(DataStoreProvider dataStoreProvider, Object obj, C3255e c3255e, Continuation continuation) {
        super(2, continuation);
        this.f25232b = dataStoreProvider;
        this.f25233c = obj;
        this.f25234d = c3255e;
    }

    public static final String a(Object obj, C3255e c3255e) {
        return "Writing data:" + obj + " for key: " + c3255e.f44413a + ".";
    }

    public static final String b(Object obj, C3255e c3255e) {
        return "Failed to write data:" + obj + " for key: " + c3255e.f44413a + ".";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f25232b, this.f25233c, this.f25234d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((o0) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25231a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
                return obj;
            }
            ResultKt.a(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.k(this.f25233c, this.f25234d, 1), 12, (Object) null);
            InterfaceC1445h dataStore = this.f25232b.getDataStore();
            n0 n0Var = new n0(this.f25234d, this.f25233c, null);
            this.f25231a = 1;
            Object o3 = A2.k.o(dataStore, n0Var, this);
            return o3 == coroutine_suspended ? coroutine_suspended : o3;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.k(this.f25233c, this.f25234d, 2), 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
