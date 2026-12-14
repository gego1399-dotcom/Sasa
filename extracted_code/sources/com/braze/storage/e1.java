package com.braze.storage;

import B5.C0182h;
import Rh.C;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class e1 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f25168b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f25169c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f25170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(Function0 function0, f1 f1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f25168b = function0;
        this.f25169c = f1Var;
        this.f25170d = str;
    }

    public static final String a(String str) {
        return C.p("Failed to ", str);
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        e1 e1Var = new e1(this.f25168b, this.f25169c, this.f25170d, continuation);
        e1Var.f25167a = obj;
        return e1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e1) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        G g8 = (G) this.f25167a;
        try {
            this.f25168b.invoke();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0182h(this.f25170d, 18), 4, (Object) null);
            this.f25169c.a(e10);
        }
        return Unit.INSTANCE;
    }
}
