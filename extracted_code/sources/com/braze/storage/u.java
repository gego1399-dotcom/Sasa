package com.braze.storage;

import b2.InterfaceC1445h;
import com.braze.support.BrazeLogger;
import dl.G;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class u extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f25279b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Set f25280c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f25281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(DataStoreProvider dataStoreProvider, Set set, Map map, Continuation continuation) {
        super(2, continuation);
        this.f25279b = dataStoreProvider;
        this.f25280c = set;
        this.f25281d = map;
    }

    public static final String a(Map map, Set set) {
        return "Failed to perform batch update with updates:" + map + " and removals:" + set;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f25279b, this.f25280c, this.f25281d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25278a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
                return obj;
            }
            ResultKt.a(obj);
            InterfaceC1445h dataStore = this.f25279b.getDataStore();
            t tVar = new t(this.f25280c, this.f25281d, null);
            this.f25278a = 1;
            Object o3 = A2.k.o(dataStore, tVar, this);
            return o3 == coroutine_suspended ? coroutine_suspended : o3;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new U.l(14, this.f25281d, this.f25280c), 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
