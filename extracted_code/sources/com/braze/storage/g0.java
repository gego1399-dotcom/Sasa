package com.braze.storage;

import A.B;
import com.braze.support.BrazeLogger;
import dl.G;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class g0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25181a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider f25182b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25183c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3255e f25184d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(DataStoreProvider dataStoreProvider, Object obj, C3255e c3255e, Continuation continuation) {
        super(2, continuation);
        this.f25182b = dataStoreProvider;
        this.f25183c = obj;
        this.f25184d = c3255e;
    }

    public static final String a(C3255e c3255e) {
        return B.m("Reading data for key: ", c3255e.f44413a, ".");
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f25182b, this.f25183c, this.f25184d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25181a;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
                return obj;
            }
            ResultKt.a(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.j(this.f25184d, 2), 12, (Object) null);
            f0 f0Var = new f0(this.f25182b.getDataStore().getData(), this.f25184d, this.f25183c);
            this.f25181a = 1;
            Object l10 = gl.a0.l(f0Var, this);
            return l10 == coroutine_suspended ? coroutine_suspended : l10;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.k(this.f25184d, this.f25183c), 8, (Object) null);
            return this.f25183c;
        }
    }

    public static final String a(C3255e c3255e, Object obj) {
        return "Failed to read data for key: " + c3255e.f44413a + ". Using default value: " + obj + ".";
    }
}
